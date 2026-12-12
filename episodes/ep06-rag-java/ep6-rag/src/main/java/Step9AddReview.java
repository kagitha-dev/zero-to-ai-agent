import java.util.List;

public class Step9AddReview {
    public static void main(String[] args) throws Exception {
        String text = args.length > 0 ? String.join(" ", args)
                : "Dropped it in a bucket of water for a minute, dried it, and it still works fine.";

        List<Rag.Entry> index = Rag.loadIndex();
        int id = index.size() + 1;
        index.add(new Rag.Entry(id, text, Rag.embedReview(text)));   // one embedding call
        Rag.saveIndex(index);                                        // one insert

        System.out.println("Added review " + id + ". The index now has " + index.size() + " reviews.");
    }
}
