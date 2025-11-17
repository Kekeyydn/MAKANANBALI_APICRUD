package com.example.makananbali;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    MyFoodClient myFoodClient;
    RecyclerView rv_food;
    FoodAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rv_food = findViewById(R.id.rv_food);
        rv_food.setHasFixedSize(true);
        rv_food.setLayoutManager(new LinearLayoutManager(this));

        myFoodClient = new MyFoodClient(this);

        adapter = new FoodAdapter(null, this);
        rv_food.setAdapter(adapter);

        getFoods();
    }

    private void getFoods() {
        myFoodClient.getInstance().getFoods().enqueue(new Callback<FoodResponse<FoodItem>>() {

            @Override
            public void onResponse(Call<FoodResponse<FoodItem>> call,
                                   Response<FoodResponse<FoodItem>> response) {

                FoodResponse<FoodItem> resp = response.body();

                if (resp != null && resp.getFoods() != null && resp.getFoods().size() > 0) {
                    adapter = new FoodAdapter(resp.getFoods(), MainActivity.this);
                    rv_food.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<FoodResponse<FoodItem>> call, Throwable t) {
                Toast.makeText(MainActivity.this, t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
