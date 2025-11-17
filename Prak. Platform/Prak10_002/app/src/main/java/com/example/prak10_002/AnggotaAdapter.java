package com.example.prak10_002;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AnggotaAdapter extends RecyclerView.Adapter<AnggotaAdapter.ViewHolder> {

    private List<Anggota> daftarAnggota;
    private Context context;

    public AnggotaAdapter(List<Anggota> daftarAnggota, Context context) {
        this.daftarAnggota = daftarAnggota;
        this.context = context;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_anggota, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Anggota anggota = daftarAnggota.get(position);
        holder.tvNama.setText(anggota.getNama());
        holder.tvDetail.setText(anggota.getDetail());
        holder.ivFoto.setImageResource(anggota.getFoto());
    }

    @Override
    public int getItemCount() {
        return daftarAnggota.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivFoto;
        TextView tvNama, tvDetail;

        public ViewHolder(View itemView) {
            super(itemView);
            ivFoto = itemView.findViewById(R.id.ivFoto);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvDetail = itemView.findViewById(R.id.tvDetail);
        }
    }
}
