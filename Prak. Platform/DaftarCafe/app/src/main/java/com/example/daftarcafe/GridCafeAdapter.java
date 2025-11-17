package com.example.daftarcafe;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;

public class GridCafeAdapter extends RecyclerView.Adapter<GridCafeAdapter.GridViewHolder> {

    private ArrayList<Cafe> listCafe;

    public GridCafeAdapter(ArrayList<Cafe> list) {
        this.listCafe = list;
    }

    @NonNull
    @Override
    public GridViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_grid_cafe, parent, false);
        return new GridViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GridViewHolder holder, int position) {
        Cafe cafe = listCafe.get(position);

        Glide.with(holder.itemView.getContext())
                .load(cafe.getPhoto())
                .into(holder.imgPhoto);

        holder.tvName.setText(cafe.getName());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), DetailCafeActivity.class);
            intent.putExtra("name", cafe.getName());
            intent.putExtra("location", cafe.getLocation());
            intent.putExtra("description", cafe.getDescription());
            intent.putExtra("price", cafe.getPriceRange());
            intent.putExtra("photo", cafe.getPhoto());
            holder.itemView.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listCafe.size();
    }

    public static class GridViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPhoto;
        TextView tvName;
        public GridViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPhoto = itemView.findViewById(R.id.img_item_photo);
            tvName = itemView.findViewById(R.id.tv_item_name);
        }
    }
}
