package com.example.perpustakaan.model;


import java.io.Serializable;

public class Borrow implements Serializable {
    private int id;
    private String namaPeminjam;
    private String judulBuku;
    private String tanggalPinjam;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNamaPeminjam() { return namaPeminjam; }
    public void setNamaPeminjam(String namaPeminjam) { this.namaPeminjam = namaPeminjam; }

    public String getJudulBuku() { return judulBuku; }
    public void setJudulBuku(String judulBuku) { this.judulBuku = judulBuku; }

    public String getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(String tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
