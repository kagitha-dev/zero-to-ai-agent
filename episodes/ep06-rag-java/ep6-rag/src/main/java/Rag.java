import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Our tiny "vector database": a list in memory, saved to index.json. */
public class Rag {
    static final String INDEX_FILE = "index.json";

    record Entry(int id, String text, float[] vector) {}
    record Hit(Entry entry, double score) {}

    static List<Entry> loadIndex() throws Exception {
        return Ollama.JSON.readValue(new File(INDEX_FILE), new TypeReference<List<Entry>>() {});
    }

    static void saveIndex(List<Entry> index) throws Exception {
        Ollama.JSON.writeValue(new File(INDEX_FILE), index);
    }

    // nomic-embed-text works best when you say what each text is:
    // "search_document: " for stored texts, "search_query: " for the question.
    static float[] embedReview(String text) throws Exception { return Ollama.embed("search_document: " + text); }
    static float[] embedQuestion(String q) throws Exception { return Ollama.embed("search_query: " + q); }

    /** R = Retrieve: score every review against the question, keep the best k. */
    static List<Hit> search(List<Entry> index, String question, int k) throws Exception {
        float[] q = embedQuestion(question);
        List<Hit> hits = new ArrayList<>();
        for (Entry e : index) hits.add(new Hit(e, Ollama.similarity(q, e.vector())));
        hits.sort(Comparator.comparingDouble(Hit::score).reversed());
        return hits.subList(0, Math.min(k, hits.size()));
    }

    /** A = Augment: the rule + the reviews we found + the question. */
    static String buildPrompt(String question, List<Hit> hits) {
        StringBuilder sb = new StringBuilder("""
                Answer only from these reviews. If they don't say, reply "I don't know".
                Put the review numbers you used in square brackets, like [1].

                """);
        for (int i = 0; i < hits.size(); i++)
            sb.append("[").append(i + 1).append("] ").append(hits.get(i).entry().text()).append('\n');
        return sb.append("\nQuestion: ").append(question).toString();
    }
}
