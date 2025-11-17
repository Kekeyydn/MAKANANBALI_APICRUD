package com.example.makananbali;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.ViewHolder> {

    List<FoodItem> foods;
    Activity activity;

    public FoodAdapter(List<FoodItem> foods, Activity activity) {
        this.foods = foods;
        this.activity = activity;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.list_item_food, parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(foods.get(position));
    }

    @Override
    public int getItemCount() {
        return foods != null ? foods.size() : 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tv_name, tv_origin, tv_description;
        ImageView posterView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tv_name = itemView.findViewById(R.id.tv_name);
            tv_origin = itemView.findViewById(R.id.tv_origin);
            tv_description = itemView.findViewById(R.id.tv_description);
            posterView = itemView.findViewById(R.id.posterView);
        }

        public void bind(FoodItem item) {
            tv_name.setText(item.getName());
            tv_origin.setText(item.getOrigin());
            tv_description.setText(item.getDescription());

            Glide.with(activity)
                    .load(item.getPoster())
                    .into(posterView);
        }
    }
}
