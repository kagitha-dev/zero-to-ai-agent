package org.example.host;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;

public class SimpleChatbot {

    public record Message (String role, String content) {}

    static ObjectMapper JSON
             = new ObjectMapper();
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        List<Message> history = new ArrayList<>();

        history.add(new Message("system", "You are AI Radar, AI concepts explainer for beginners, " +
                "you explain with writing article about ai concept user asks starts with simple and well known metaphore first and " +
                "then explain any concept with 2 - 6 bullet points list. If someone asks you who you are or your capabilities then reply with one line statement"));

        while(true) {

            Message message = new Message("user", scanner.nextLine());

            history.add(message);

            String body = getBody(history);

            String reply = chat(body);

            Message assistantMessage = new Message("assistant", reply);
            history.add(assistantMessage);

            System.out.println(reply);
        }

    }

    public static String getBody(List<Message> messages) throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("model", "qwen3.5:4b");
        body.put("messages", messages);
        body.put("think", false);
        body.put("stream", false);

        return JSON.writeValueAsString(body);
    }

    public static String chat(String body) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:11434/api/chat"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        String reply = JSON.readTree(response.body()).path("message").path("content").asText();

        return reply;

    }

}
