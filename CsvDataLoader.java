package com.example.Weather_data_forecasting.util;

import com.example.Weather_data_forecasting.model.Weather;
import com.example.Weather_data_forecasting.repository.WeatherRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvDataLoader implements CommandLineRunner {

    @Autowired
    private WeatherRepository repository;

    @Override
    public void run(String... args) throws Exception {

        if (repository.count() > 0) {
            System.out.println("Weather data already loaded.");
            return;
        }

        List<Weather> weatherList = new ArrayList<>();

        ClassPathResource resource =
                new ClassPathResource("data/delhi_weather.csv");

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(resource.getInputStream()))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                // 1️⃣ Convert datetime_utc → LocalDate
                LocalDateTime dateTime =
                        LocalDateTime.parse(data[0], formatter);
                LocalDate date = dateTime.toLocalDate();

                Weather weather = new Weather();
                weather.setDate(date);
                weather.setTemperature(Double.parseDouble(data[1]));
                weather.setHumidity(Double.parseDouble(data[2]));
                weather.setPressure(Double.parseDouble(data[3]));
                weather.setHeatIndex(Double.parseDouble(data[4]));
                weather.setWeatherCondition(data[5]);

                weatherList.add(weather);
            }
        }

        repository.saveAll(weatherList);
        System.out.println("CSV weather data loaded successfully!");
    }
}