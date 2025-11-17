package com.example.plantp10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TanamanAdapter extends RecyclerView.Adapter<TanamanAdapter.ViewHolder> {

    private List<Tanaman> daftarTanaman;
    private Context context;
    private int mode;

    public TanamanAdapter(List<Tanaman> daftarTanaman, Context context, int mode) {
        this.daftarTanaman = daftarTanaman;
        this.context = context;
        this.mode = mode;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        if (mode == 1) {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tanaman, parent, false);
        } else if (mode == 2) {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_grid_tanaman, parent, false);
        } else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_card_tanaman, parent, false);
        }
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Tanaman tanaman = daftarTanaman.get(position);
        holder.tvNama.setText(tanaman.getNama());
        holder.tvJenis.setText(tanaman.getJenis());
        holder.ivGambar.setImageResource(tanaman.getGambar());
    }

    @Override
    public int getItemCount() {
        return daftarTanaman.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivGambar;
        TextView tvNama, tvJenis;

        public ViewHolder(View itemView) {
            super(itemView);
            ivGambar = itemView.findViewById(R.id.ivGambar);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvJenis = itemView.findViewById(R.id.tvJenis);
        }
    }
}
