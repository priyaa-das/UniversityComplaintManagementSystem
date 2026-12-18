package com.sec.complaintmanagement;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class ComplaintMLService {

    private static final String API_URL =
            "http://127.0.0.1:5000/predict";

    public static String classifyComplaint(String complaint)
            throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        String json = "{\"complaint\":\""
                + escapeJson(complaint) + "\"}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(
                        json, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "ML API Error: " + response.body()
            );
        }

        Pattern pattern = Pattern.compile(
                "\"predicted_category\"\\s*:\\s*\"([^\"]*)\""
        );

        Matcher matcher = pattern.matcher(response.body());

        if (matcher.find()) {
            return matcher.group(1);
        }

        throw new RuntimeException(
                "Prediction not found in API response."
        );
    }

    private static String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
}
