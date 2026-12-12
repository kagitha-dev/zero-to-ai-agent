import java.util.List;

public class Step5Compare {
    public static void main(String[] args) throws Exception {
        List<String> s = List.of("It gets too hot", "Works like a hand warmer", "Camera is so sharp");
        List<float[]> v = Ollama.embed(s);

        show(s.get(0), s.get(1), Ollama.similarity(v.get(0), v.get(1)));
        show(s.get(0), s.get(2), Ollama.similarity(v.get(0), v.get(2)));
        show(s.get(1), s.get(2), Ollama.similarity(v.get(1), v.get(2)));
    }

    static void show(String a, String b, double score) {
        System.out.printf("%.2f   \"%s\"  vs  \"%s\"%n", score, a, b);
    }
}
