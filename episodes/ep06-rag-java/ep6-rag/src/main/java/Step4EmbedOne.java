import java.util.Arrays;

public class Step4EmbedOne {
    public static void main(String[] args) throws Exception {
        float[] v = Ollama.embed("It gets too hot");
        System.out.println("How many numbers: " + v.length);
        System.out.println("First 8         : " + Arrays.toString(Arrays.copyOf(v, 8)));
    }
}
