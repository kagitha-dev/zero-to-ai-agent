import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Two calls to Ollama: chat (the LLM) and embed (text to numbers). */
public class Ollama {
    static final String URL = System.getenv().getOrDefault("OLLAMA_URL", "http://localhost:11434");
    static final String CHAT_MODEL = "qwen3.5:9b";
    static final String EMBED_MODEL = "nomic-embed-text";

    static final ObjectMapper JSON = new ObjectMapper();
    static final HttpClient HTTP = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).build();

    record Reply(String text, int promptTokens, double seconds) {}

    /** Send one prompt to the LLM and wait for the whole answer. */
    static Reply chat(String prompt) throws Exception {
        var body = Map.of(
                "model", CHAT_MODEL,
                "stream", false,
                "think", false,
                "messages", List.of(Map.of("role", "user", "content", prompt)));
        JsonNode r = post("/api/chat", body);
        return new Reply(
                r.path("message").path("content").asText().strip(),
                r.path("prompt_eval_count").asInt(),       // tokens the model actually read
                r.path("total_duration").asLong() / 1e9);  // nanoseconds to seconds
    }

    /** Turn many texts into embeddings in one call. */
    static List<float[]> embed(List<String> texts) throws Exception {
        JsonNode r = post("/api/embed", Map.of("model", EMBED_MODEL, "input", texts));
        List<float[]> out = new ArrayList<>();
        for (JsonNode vector : r.path("embeddings")) {
            float[] v = new float[vector.size()];
            for (int i = 0; i < v.length; i++) v[i] = (float) vector.get(i).asDouble();
            out.add(v);
        }
        return out;
    }

    static float[] embed(String text) throws Exception {
        return embed(List.of(text)).get(0);
    }

    /** Cosine similarity: 1 = same meaning, near 0 = unrelated. */
    static double similarity(float[] a, float[] b) {
        double dot = 0, lenA = 0, lenB = 0;
        for (int i = 0; i < a.length; i++) {
            dot += a[i] * b[i];
            lenA += a[i] * a[i];
            lenB += b[i] * b[i];
        }
        return dot / (Math.sqrt(lenA) * Math.sqrt(lenB));
    }

    private static JsonNode post(String path, Object body) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create(URL + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(JSON.writeValueAsString(body)))
                .build();
        HttpResponse<String> response = HTTP.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200)
            throw new IllegalStateException("Ollama said " + response.statusCode() + ": " + response.body());
        return JSON.readTree(response.body());
    }
}
