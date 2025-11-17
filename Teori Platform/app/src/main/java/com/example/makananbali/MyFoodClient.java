package com.example.makananbali;

import android.content.Context;

public class MyFoodClient {

    MyFoodApi api;

    public MyFoodClient(Context context) {
        api = RetrofitBuilder
                .builder(context)
                .create(MyFoodApi.class);
    }

    public MyFoodApi getInstance() {
        return api;
    }
}
