package com.example.kelompokproject.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kelompokproject.R;
import com.example.kelompokproject.activities.ListAnggotaActivity;
import com.example.kelompokproject.activities.UpdateActivity;
import com.example.kelompokproject.db.DbHelper;
import com.example.kelompokproject.model.Anggota;

import java.io.Serializable;
import java.util.ArrayList;

public class AnggotaAdapter extends RecyclerView.Adapter<AnggotaAdapter.AnggotaViewHolder> {

    private ArrayList<Anggota> listAnggota = new ArrayList<>();
    private Activity activity;
    private DbHelper dbHelper;

    public AnggotaAdapter(Activity activity) {
        this.activity = activity;
        dbHelper = new DbHelper(activity);
    }

    public void setListAnggota(ArrayList<Anggota> list) {
        if (list.size() > 0) this.listAnggota.clear();
        this.listAnggota.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AnggotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_anggota, parent, false);
        return new AnggotaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnggotaViewHolder holder, int position) {
        Anggota anggota = listAnggota.get(position);

        holder.tvNama.setText(anggota.getNama());
        holder.tvNim.setText("NIM: " + anggota.getNim());
        holder.tvEmail.setText("Email: " + anggota.getEmail());
        holder.tvKelompok.setText("Kelompok: " + anggota.getKelompok());
        holder.tvAplikasi.setText("Aplikasi: " + anggota.getAplikasi());

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(activity, UpdateActivity.class);
            intent.putExtra("anggota", (Serializable) anggota);
            activity.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("Konfirmasi hapus");
            builder.setMessage("Yakin ingin menghapus anggota ini?");
            builder.setPositiveButton("YA", (dialog, which) -> {
                dbHelper.deleteAnggota(anggota.getId());
                Toast.makeText(activity, "Data berhasil dihapus!", Toast.LENGTH_SHORT).show();

                Intent i = new Intent(activity, ListAnggotaActivity.class);
                activity.startActivity(i);
                activity.finish();
            });
            builder.setNegativeButton("TIDAK", (dialog, which) -> dialog.dismiss());
            builder.create().show();
        });
    }

    @Override
    public int getItemCount() {
        return listAnggota.size();
    }

    public static class AnggotaViewHolder extends RecyclerView.ViewHolder {
        final TextView tvNama, tvNim, tvEmail, tvKelompok, tvAplikasi;
        final Button btnEdit, btnDelete;

        public AnggotaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tv_item_nama);
            tvNim = itemView.findViewById(R.id.tv_item_nim);
            tvEmail = itemView.findViewById(R.id.tv_item_email);
            tvKelompok = itemView.findViewById(R.id.tv_item_kelompok);
            tvAplikasi = itemView.findViewById(R.id.tv_item_aplikasi);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}
