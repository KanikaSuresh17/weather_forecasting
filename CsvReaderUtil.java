package com.example.Weather_data_forecasting.util;


import com.example.Weather_data_forecasting.model.Weather;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvReaderUtil {

    public List<Weather> readCsv(MultipartFile file) {

        List<Weather> list = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(new InputStreamReader(file.getInputStream()))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Weather weather = new Weather();
                weather.setDate(LocalDate.parse(data[0]));
                weather.setTemperature(Double.parseDouble(data[1]));
                weather.setHumidity(Double.parseDouble(data[2]));
                weather.setPressure(Double.parseDouble(data[3]));
                weather.setHeatIndex(Double.parseDouble(data[4]));
                weather.setWeatherCondition(data[5]);

                list.add(weather);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
