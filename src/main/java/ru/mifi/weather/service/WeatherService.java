
package ru.mifi.weather.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

public class WeatherService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void printWeather(String json, int limit) throws IOException {

        JsonNode root = objectMapper.readTree(json);

        // Текущая температура
        JsonNode fact = root.path("fact");

        if (fact.path("temp").isMissingNode()
                || !fact.path("temp").isNumber()) {
            throw new IOException("Не удалось получить текущую температуру");
        }

        int currentTemperature = fact.path("temp").asInt();

        // Средняя температура по прогнозу
        JsonNode forecasts = root.path("forecasts");

        double totalTemperature = 0;
        int count = 0;

        for (int i = 0; i < Math.min(limit, forecasts.size()); i++) {

            JsonNode tempAvg = forecasts.get(i)
                    .path("parts")
                    .path("day")
                    .path("temp_avg");

            if (tempAvg.isNumber()) {
                totalTemperature += tempAvg.asDouble();
                count++;
            }
        }

        if (count == 0) {
            throw new IOException("Нет данных для расчёта средней температуры");
        }

        double averageTemperature = totalTemperature / count;

        System.out.println("\n========== ПОГОДА ==========");
        System.out.println("Текущая температура: "
                + currentTemperature + " °C");

        System.out.println("Средняя температура за "
                + count + " дней: "
                + String.format("%.2f", averageTemperature) + " °C");

        System.out.println("============================");
    }
}
