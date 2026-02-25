package com.example.Weather_data_forecasting.service;


import com.example.Weather_data_forecasting.dto.MonthlyTemperatureStatsDTO;
import com.example.Weather_data_forecasting.model.Weather;
import com.example.Weather_data_forecasting.repository.WeatherRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository repository;

    public void saveAll(List<Weather> weatherList) {
        repository.saveAll(weatherList);
    }

    public Weather getByDate(LocalDate date) {
        return repository.findByDate(date).orElse(null);
    }

    public List<Weather> getByMonth(int year, int month) {
        return repository.findByMonthAndYear(year, month);
    }

    public List<MonthlyTemperatureStatsDTO> getStats(int year) {

        List<MonthlyTemperatureStatsDTO> result = new ArrayList<>();

        for (int month = 1; month <= 12; month++) {

            List<Double> temps = repository.getTemperatures(year, month);
            if (temps.isEmpty()) continue;

            Collections.sort(temps);

            double min = temps.get(0);
            double max = temps.get(temps.size() - 1);

            double median;
            int size = temps.size();
            if (size % 2 == 0) {
                median = (temps.get(size / 2 - 1) + temps.get(size / 2)) / 2;
            } else {
                median = temps.get(size / 2);
            }

            result.add(new MonthlyTemperatureStatsDTO(month, max, min, median));
        }
        return result;
    }
}