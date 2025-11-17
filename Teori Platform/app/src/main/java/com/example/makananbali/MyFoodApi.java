package com.example.makananbali;

import retrofit2.Call;
import retrofit2.http.GET;

public interface MyFoodApi {

    @GET("foods.json")
    Call<FoodResponse<FoodItem>> getFoods();
}
