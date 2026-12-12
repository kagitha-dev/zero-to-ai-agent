public class Step2ThreeReviews {
    public static void main(String[] args) throws Exception {
        String prompt = """
                Here are customer reviews of the %s:
                1. Works like a hand warmer during BGMI
                2. Too hot to hold after 20 minutes of play
                3. Camera is so sharp, love it

                Question: Does it heat up while gaming?
                Answer in two lines, and say which review numbers you used.
                """.formatted(Step1NoReviews.PHONE);
        System.out.println(Ollama.chat(prompt).text());
    }
}
