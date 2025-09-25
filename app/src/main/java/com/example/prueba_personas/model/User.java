package com.example.prueba_personas.model;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("name")
    private Name name;
    @SerializedName("email")
    private String email;
    @SerializedName("picture")
    private Picture picture;
    @SerializedName("location")
    private Location location;

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Picture getPicture() {
        return picture;
    }

    public void setPicture(Picture picture) {
        this.picture = picture;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}