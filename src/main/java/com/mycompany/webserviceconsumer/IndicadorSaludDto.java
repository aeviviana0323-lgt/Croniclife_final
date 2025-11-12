package com.mycompany.webserviceconsumer;

public class IndicadorSaludDto {
    private String year;   // campo "date" del WB
    private Double value;  // campo "value"

    public IndicadorSaludDto() {}
    public IndicadorSaludDto(String year, Double value) { 
        this.year = year; 
        this.value = value; 
    }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }
}
