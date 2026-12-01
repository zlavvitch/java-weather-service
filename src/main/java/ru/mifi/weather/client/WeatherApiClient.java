
package ru.mifi.weather.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class WeatherApiClient {

    private static final String API_URL =
            "https://api.weather.yandex.ru/v2/forecast";

    private final HttpClient httpClient;
    private final String apiKey;

    public WeatherApiClient(String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalArgumentException(
                    "Не указан API-ключ Яндекс Погоды"
            );
        }

        this.apiKey = apiKey;

        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public String getForecast(double latitude, double longitude, int limit)
            throws IOException, InterruptedException {

        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Некорректная широта");
        }

        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Некорректная долгота");
        }

        if (limit <= 0) {
            throw new IllegalArgumentException(
                    "Количество дней должно быть больше нуля"
            );
        }

        String url = API_URL
                + "?lat=" + latitude
                + "&lon=" + longitude
                + "&limit=" + limit;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("X-Yandex-Weather-Key", apiKey)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Ошибка API. HTTP статус: "
                            + response.statusCode()
                            + ". Ответ: " + response.body()
            );
        }

        return response.body();
    }
}
