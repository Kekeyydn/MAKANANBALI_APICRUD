package com.example.perpustakaan.adapter;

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

import com.example.perpustakaan.R;
import com.example.perpustakaan.activities.ListBorrowActivity;
import com.example.perpustakaan.activities.UpdateActivity;
import com.example.perpustakaan.db.DbHelper;
import com.example.perpustakaan.model.Borrow;

import java.io.Serializable;
import java.util.ArrayList;

public class BorrowAdapter extends RecyclerView.Adapter<BorrowAdapter.BorrowViewHolder> {

    private ArrayList<Borrow> list = new ArrayList<>();
    private Activity activity;
    private DbHelper dbHelper;

    public BorrowAdapter(Activity activity) {
        this.activity = activity;
        dbHelper = new DbHelper(activity);
    }

    public void setList(ArrayList<Borrow> data) {
        if (data.size() > 0) this.list.clear();
        this.list.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BorrowViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_borrow, parent, false);
        return new BorrowViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull BorrowViewHolder holder, int position) {
        Borrow b = list.get(position);
        holder.tvNama.setText(b.getNamaPeminjam());
        holder.tvJudul.setText("Buku: " + b.getJudulBuku());
        holder.tvTanggal.setText("Tanggal: " + b.getTanggalPinjam());
        holder.tvStatus.setText("Status: " + b.getStatus());

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(activity, UpdateActivity.class);
            intent.putExtra("borrow", (Serializable) b);
            activity.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("Konfirmasi");
            builder.setMessage("Hapus data ini?");
            builder.setPositiveButton("YA", (dialog, which) -> {
                dbHelper.deleteBorrow(b.getId());
                Toast.makeText(activity, "Data dihapus", Toast.LENGTH_SHORT).show();
                Intent i = new Intent(activity, ListBorrowActivity.class);
                activity.startActivity(i);
                activity.finish();
            });
            builder.setNegativeButton("TIDAK", (dialog, which) -> dialog.dismiss());
            builder.create().show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class BorrowViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvJudul, tvTanggal, tvStatus;
        Button btnEdit, btnDelete;

        public BorrowViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tv_nama);
            tvJudul = itemView.findViewById(R.id.tv_judul);
            tvTanggal = itemView.findViewById(R.id.tv_tanggal);
            tvStatus = itemView.findViewById(R.id.tv_status);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}
