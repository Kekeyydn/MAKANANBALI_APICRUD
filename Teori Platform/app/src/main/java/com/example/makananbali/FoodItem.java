package com.example.makananbali;

import com.google.gson.annotations.SerializedName;

public class FoodItem {

    @SerializedName("id")
    int id;

    @SerializedName("name")
    String name;

    @SerializedName("origin")
    String origin;

    @SerializedName("description")
    String description;

    @SerializedName("poster")
    String poster;

    public int getId() { return id; }
    public String getName() { return name; }
    public String getOrigin() { return origin; }
    public String getDescription() { return description; }
    public String getPoster() { return poster; }
}
