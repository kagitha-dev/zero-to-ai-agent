import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.util.List;

public class Reviews {
    record Review(int id, int rating, String text) {}

    static List<Review> load(String file) throws Exception {
        return Ollama.JSON.readValue(new File(file), new TypeReference<List<Review>>() {});
    }

    /** All reviews as numbered lines, ready to paste into a prompt. */
    static String asText(List<Review> reviews) {
        StringBuilder sb = new StringBuilder();
        for (Review r : reviews) sb.append(r.id()).append(". ").append(r.text()).append('\n');
        return sb.toString();
    }
}
