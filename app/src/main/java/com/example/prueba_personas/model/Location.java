package com.example.prueba_personas.model;

import com.google.gson.annotations.SerializedName;

public class Location {
    @SerializedName("country")
    private String country;

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}