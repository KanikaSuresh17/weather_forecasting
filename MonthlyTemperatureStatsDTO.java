package com.example.Weather_data_forecasting.dto;


public class MonthlyTemperatureStatsDTO {

    private int month;
    private Double maxTemp;
    private Double minTemp;
    private Double medianTemp;

    public MonthlyTemperatureStatsDTO(int month, Double maxTemp,
                                      Double minTemp, Double medianTemp) {
        this.month = month;
        this.maxTemp = maxTemp;
        this.minTemp = minTemp;
        this.medianTemp = medianTemp;
    }

    public int getMonth() {
        return month;
    }

    public Double getMaxTemp() {
        return maxTemp;
    }

    public Double getMinTemp() {
        return minTemp;
    }

    public Double getMedianTemp() {
        return medianTemp;
    }
}