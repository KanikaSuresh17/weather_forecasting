package com.example.Weather_data_forecasting.repository;



import com.example.Weather_data_forecasting.model.Weather;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {

    Optional<Weather> findByDate(LocalDate date);

    @Query("SELECT w FROM Weather w WHERE YEAR(w.date) = :year AND MONTH(w.date) = :month")
    List<Weather> findByMonthAndYear(int year, int month);

    @Query("SELECT w.temperature FROM Weather w WHERE YEAR(w.date) = :year AND MONTH(w.date) = :month")
    List<Double> getTemperatures(int year, int month);
}