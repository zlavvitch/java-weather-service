package ru.mifi.weather;

import ru.mifi.weather.client.WeatherApiClient;
import ru.mifi.weather.service.WeatherService;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        String apiKey = System.getenv("YANDEX_WEATHER_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("Не найден API-ключ Yandex Weather.");
            return;
        }

        double latitude = 55.75;
        double longitude = 37.62;
        int limit = 5;

        WeatherApiClient client = new WeatherApiClient(apiKey);
        WeatherService weatherService = new WeatherService();

        try {
            String json = client.getForecast(latitude, longitude, limit);

            System.out.println("Полный ответ Yandex Weather API:");
            System.out.println(json);

            weatherService.printWeather(json, limit);

        } catch (IOException e) {
            System.out.println("Ошибка API: " + e.getMessage());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Запрос прерван.");
        }
    }
}