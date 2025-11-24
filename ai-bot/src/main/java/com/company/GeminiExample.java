package com.company;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class GeminiExample {

    // 🔑 API kalit
    private static final String API_KEY = "AIzaSyBwGlAOUHX5yhtE1PmllvxNrfbYxAGOlQo";
    private static final String MODEL = "gemini-2.5-flash-preview-05-20";

    public static void main(String[] args) throws Exception {
        String response = askGemini("Explain the difference between Java and JavaScript.");
        System.out.println("💬 Gemini javobi:\n" + response);
    }

    public static String askGemini(String question) throws Exception {
        // 1️⃣ So‘rov JSON
        String bodyJson = String.format("""
            {
              "contents": [
                {
                  "role": "user",
                  "parts": [
                    { "text": "%s" }
                  ]
                }
              ]
            }
            """, question.replace("\"", "\\\""));

        // 2️⃣ HTTP so‘rovni tayyorlash
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/models/"
                        + MODEL + ":generateContent?key=" + API_KEY))
                .header("Content-Type", "application/json")
                .timeout(Duration.ofSeconds(30))
                .POST(HttpRequest.BodyPublishers.ofString(bodyJson))
                .build();

        // 3️⃣ Yuborish
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // 4️⃣ Natija tekshirish
        if (response.statusCode() != 200) {
            System.out.println("⚠️ Xatolik: " + response.statusCode());
            System.out.println(response.body());
            return null;
        }

        // 5️⃣ JSON dan matnni ajratib olish
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.body());
        JsonNode textNode = json.at("/candidates/0/content/parts/0/text");

        if (!textNode.isMissingNode()) {
            return textNode.asText();
        } else {
            return "⚠️ Javobni tahlil qilib bo‘lmadi:\n" + response.body();
        }
    }
}
