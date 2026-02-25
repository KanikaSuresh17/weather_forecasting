package com.example.Weather_data_forecasting.controller;


import com.example.Weather_data_forecasting.dto.MonthlyTemperatureStatsDTO;
import com.example.Weather_data_forecasting.model.Weather;
import com.example.Weather_data_forecasting.service.WeatherService;
import com.example.Weather_data_forecasting.util.CsvReaderUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @Autowired
    private CsvReaderUtil csvReaderUtil;

    @PostMapping("/upload")
    public String uploadCsv(@RequestParam("file") MultipartFile file) {
        List<Weather> weatherList = csvReaderUtil.readCsv(file);
        service.saveAll(weatherList);
        return "CSV uploaded successfully";
    }

    @GetMapping("/date/{date}")
    public Weather getByDate(@PathVariable LocalDate date) {
        return service.getByDate(date);
    }

    @GetMapping("/month/{year}/{month}")
    public List<Weather> getByMonth(
            @PathVariable int year,
            @PathVariable int month) {
        return service.getByMonth(year, month);
    }

    @GetMapping("/stats/{year}")
    public List<MonthlyTemperatureStatsDTO> getStats(@PathVariable int year) {
        return service.getStats(year);
    }
}