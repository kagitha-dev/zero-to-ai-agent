public class Step1NoReviews {
    static final String PHONE = "Zentro Z9 5G";   // a made-up phone, so the model cannot know it

    public static void main(String[] args) throws Exception {
        var reply = Ollama.chat("Does the " + PHONE + " heat up while gaming? Answer in two lines.");
        System.out.println(reply.text());
    }
}
