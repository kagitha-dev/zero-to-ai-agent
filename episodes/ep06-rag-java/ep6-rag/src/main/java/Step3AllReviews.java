import java.util.Scanner;

public class Step3AllReviews {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {

        System.out.println("Enter phone models");
        String phones = scanner.nextLine();
        boolean threePhones = phones.length() > 0 && phones.equals("abc");

        String reviews = "PHONE A REVIEWS\n" + Reviews.asText(Reviews.load("reviews.json"));
        String question = "Does Phone A heat up while gaming?";
        if (threePhones) {
            reviews += "\nPHONE B REVIEWS\n" + Reviews.asText(Reviews.load("reviews-phone-b.json"))
                     + "\nPHONE C REVIEWS\n" + Reviews.asText(Reviews.load("reviews-phone-c.json"));
            question = "Which phone runs coolest while gaming: A, B or C?";
        }
        String prompt = reviews + "\nQuestion: " + question + "\nAnswer in two lines, from the reviews only.";

        System.out.printf("We sent      : %,d characters, roughly %,d tokens%n", prompt.length(), prompt.length() / 4);
        var reply = Ollama.chat(prompt);
        System.out.printf("Model read   : %,d tokens%n", reply.promptTokens());
        System.out.printf("Time taken   : %.1f seconds%n", reply.seconds());
        System.out.println("Answer       : " + reply.text());
    }
}
