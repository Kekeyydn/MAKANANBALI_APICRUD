package com.example.makananbali;

import java.util.List;

public class FoodResponse<T> {

    List<T> foods;

    public List<T> getFoods() {
        return foods;
    }

    public void setFoods(List<T> foods) {
        this.foods = foods;
    }
}
