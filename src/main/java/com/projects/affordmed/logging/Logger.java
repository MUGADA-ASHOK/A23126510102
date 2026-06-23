package com.projects.affordmed.logging;

import org.springframework.beans.factory.annotation.Value;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public final class Logger {

    private static final String LOG_API_URL = "http://20.244.56.144/evaluation-service/logs";
    @Value("${affordmed.token}")
    private static String BEARER_TOKEN;

    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private Logger() {

    }

    public static void log(
            String stack,
            String level,
            String pkg,
            String message
    ) {

        try {

            String body = String.format(
                    "{\"stack\":\"%s\",\"level\":\"%s\",\"package\":\"%s\",\"message\":\"%s\"}",
                    stack,
                    level,
                    pkg,
                    escapeJson(message)
            );

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(URI.create(LOG_API_URL))
                            .header("Content-Type", "application/json")
                            .header("Authorization",
                                    "Bearer " + BEARER_TOKEN)
                            .POST(
                                    HttpRequest.BodyPublishers
                                            .ofString(body)
                            )
                            .build();

            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            System.out.println(
                    "Log API Status : "
                            + response.statusCode()
            );

            if(response.statusCode() >= 400) {

                System.out.println(
                        "Log API Error : "
                                + response.body()
                );
            }

        } catch (Exception e) {

            System.err.println(
                    "Failed to send log : "
                            + e.getMessage()
            );
        }
    }
    private static String escapeJson(String input) {
        if (input == null) return "";
        return input
                .replace("\\", "\\\\")   // backslash first
                .replace("\"", "\\\"")   // double quote
                .replace("\n", "\\n")    // newline
                .replace("\r", "\\r");   // carriage return
    }
}

