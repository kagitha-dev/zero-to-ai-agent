import java.util.ArrayList;
import java.util.List;

public class Step6Index {
    public static void main(String[] args) throws Exception {
        List<Reviews.Review> reviews = Reviews.load("reviews.json");
        List<Rag.Entry> index = new ArrayList<>();
        long start = System.currentTimeMillis();

        int batch = 50;   // 50 reviews per call instead of 2,000 separate calls
        for (int from = 0; from < reviews.size(); from += batch) {
            List<Reviews.Review> part = reviews.subList(from, Math.min(from + batch, reviews.size()));
            List<String> texts = part.stream().map(r -> "search_document: " + r.text()).toList();
            List<float[]> vectors = Ollama.embed(texts);
            for (int i = 0; i < part.size(); i++)
                index.add(new Rag.Entry(part.get(i).id(), part.get(i).text(), vectors.get(i)));
            System.out.printf("Embedded %,d of %,d%n", index.size(), reviews.size());
        }

        Rag.saveIndex(index);
        System.out.printf("Saved %,d reviews to %s in %.0f seconds%n",
                index.size(), Rag.INDEX_FILE, (System.currentTimeMillis() - start) / 1000.0);
    }
}
