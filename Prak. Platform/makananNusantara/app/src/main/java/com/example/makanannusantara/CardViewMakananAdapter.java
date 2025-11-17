package com.example.makanannusantara;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import java.util.ArrayList;

public class CardViewMakananAdapter extends RecyclerView.Adapter<CardViewMakananAdapter.CardViewViewHolder> {

    private ArrayList<Makanan> listMakanan;

    public CardViewMakananAdapter(ArrayList<Makanan> list) {
        this.listMakanan = list;
    }

    @NonNull
    @Override
    public CardViewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_card_makanan, parent, false);
        return new CardViewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewViewHolder holder, int position) {
        Makanan makanan = listMakanan.get(position);

        Glide.with(holder.itemView.getContext())
                .load(makanan.getPhoto())
                .apply(new RequestOptions().override(100, 100))
                .into(holder.imgPhoto);

        holder.tvName.setText(makanan.getName());
        holder.tvProvinsi.setText(makanan.getProvinsi());

        holder.cardView.setOnClickListener(v -> {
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

    public static class CardViewViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPhoto;
        TextView tvName, tvProvinsi;
        CardView cardView;

        public CardViewViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPhoto = itemView.findViewById(R.id.img_item_photo);
            tvName = itemView.findViewById(R.id.tv_item_name);
            tvProvinsi = itemView.findViewById(R.id.tv_item_provinsi);
            cardView = (CardView) itemView;
        }
    }
}
