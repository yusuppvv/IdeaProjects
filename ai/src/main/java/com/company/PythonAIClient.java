package com.company;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.*;

public class PythonAIClient {
    public static void main(String[] args) throws Exception {
        String userText = "Java nima? Faqat tahlil qildim dima";
        String json = new Gson().toJson(new Request(userText));

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:5000/predict"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Python AI javobi: " + response.body());
    }

    static class Request {
        String text;
        Request(String text) { this.text = text; }
    }
}
