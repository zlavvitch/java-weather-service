# Java Weather Service

Консольное Java-приложение для получения метеорологических данных с помощью Yandex Weather API.

## Возможности

- Получение погодных данных по географическим координатам.
- Отправка GET-запросов к Yandex Weather API.
- Передача API-ключа через заголовок `X-Yandex-Weather-Key`.
- Вывод полного JSON-ответа сервиса.
- Получение текущей температуры (`fact.temp`).
- Расчёт средней температуры по прогнозу за выбранное количество дней.

## Технологии

- Java 17
- Maven
- Jackson
- JUnit 5
- Java HTTP Client

## Структура проекта

```text
src/main/java/ru/mifi/weather/
├── Main.java
├── client/
│   └── WeatherApiClient.java
└── service/
    └── WeatherService.java
```

## Настройка

Для работы приложения необходим API-ключ Yandex Weather.

Получить ключ можно в [консоли Яндекс Погоды](https://yandex.ru/pogoda/b2b/console/home).

Перед запуском установите переменную окружения:

```bash
export YANDEX_WEATHER_API_KEY="your_api_key"
```

В IntelliJ IDEA также можно указать эту переменную в Environment variables конфигурации запуска.

## Запуск

1. Откройте проект в IntelliJ IDEA.
2. Убедитесь, что настроен API-ключ.
3. Запустите класс `Main.java`.

По умолчанию используются координаты Москвы:

- Latitude: 55.75
- Longitude: 37.62
- Количество дней прогноза: 5

## Сборка

```bash
mvn clean compile
```

## Источник данных

[Документация Yandex Weather API](https://yandex.ru/dev/weather/doc/ru/concepts/how-to)

