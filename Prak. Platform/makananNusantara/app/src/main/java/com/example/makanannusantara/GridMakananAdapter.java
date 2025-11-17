package com.example.makanannusantara;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import java.util.ArrayList;

public class GridMakananAdapter extends RecyclerView.Adapter<GridMakananAdapter.GridViewHolder> {

    private ArrayList<Makanan> listMakanan;

    public GridMakananAdapter(ArrayList<Makanan> list) {
        this.listMakanan = list;
    }

    @NonNull
    @Override
    public GridViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_grid_makanan, parent, false);
        return new GridViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GridViewHolder holder, int position) {
        Makanan makanan = listMakanan.get(position);

        Glide.with(holder.itemView.getContext())
                .load(makanan.getPhoto())
                .apply(new RequestOptions().override(150, 150))
                .into(holder.imgPhoto);

        holder.tvName.setText(makanan.getName());
        holder.tvProvinsi.setText(makanan.getProvinsi());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), DetailMakanan.class);
            intent.putExtra("name", makanan.getName());
            intent.putExtra("provinsi", makanan.getProvinsi());
            intent.putExtra("daerah", makanan.getDaerah());
            intent.putExtra("detail", makanan.getDetail());
            intent.putExtra("photo", makanan.getPhoto());
            holder.itemView.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listMakanan.size();
    }

    public static class GridViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPhoto;
        TextView tvName, tvProvinsi;

        public GridViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPhoto = itemView.findViewById(R.id.img_item_photo);
            tvName = itemView.findViewById(R.id.tv_item_name);
            tvProvinsi = itemView.findViewById(R.id.tv_item_provinsi);
        }
    }
}
