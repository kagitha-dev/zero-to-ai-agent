import java.util.List;

public class Step7Ask {
    public static void main(String[] args) throws Exception {
        String question = args.length > 0 ? String.join(" ", args) : "Does it heat up while gaming?";
        List<Rag.Entry> index = Rag.loadIndex();

        // R: retrieve
        List<Rag.Hit> hits = Rag.search(index, question, 3);
        System.out.println("Question: " + question + "\n\nNearest 3 of " + index.size() + ":");
        for (Rag.Hit h : hits) System.out.printf("  %.2f  %s%n", h.score(), h.entry().text());

        // A: augment
        String prompt = Rag.buildPrompt(question, hits);

        // G: generate
        var reply = Ollama.chat(prompt);
        System.out.printf("%nModel read %,d tokens in %.1f seconds%n", reply.promptTokens(), reply.seconds());
        System.out.println("Answer: " + reply.text());
    }
}
