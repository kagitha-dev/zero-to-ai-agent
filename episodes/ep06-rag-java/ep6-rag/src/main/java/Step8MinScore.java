import java.util.List;

public class Step8MinScore {
    static final double MIN_SCORE = 0.60;   // tune this: look at the scores step 7 prints

    public static void main(String[] args) throws Exception {
        String question = args.length > 0 ? String.join(" ", args) : "Will it rain in Hyderabad tomorrow?";
        List<Rag.Entry> index = Rag.loadIndex();

        List<Rag.Hit> hits = Rag.search(index, question, 3);
        System.out.println("Question: " + question + "\n\nNearest 3 (it always finds 3):");
        for (Rag.Hit h : hits) System.out.printf("  %.2f  %s%n", h.score(), h.entry().text());

        List<Rag.Hit> good = hits.stream().filter(h -> h.score() >= MIN_SCORE).toList();
        System.out.printf("%nAbove %.2f: %d of %d%n", MIN_SCORE, good.size(), hits.size());

        if (good.isEmpty()) {
            System.out.println("Answer: I don't know. No review is close enough to this question.");
            return;   // we never call the LLM
        }
        System.out.println("Answer: " + Ollama.chat(Rag.buildPrompt(question, good)).text());
    }
}
