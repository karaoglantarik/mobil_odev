package com.mobil_odev.model;

public class History {

    private int id;
    private String city;
    private String temperature;

    public History(int id, String city, String temperature) {
        this.id = id;
        this.city = city;
        this.temperature = temperature;
    }

    public int getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public String getTemperature() {
        return temperature;
    }
}