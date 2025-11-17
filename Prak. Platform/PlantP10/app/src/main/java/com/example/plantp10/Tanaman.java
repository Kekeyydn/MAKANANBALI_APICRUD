package com.example.plantp10;

public class Tanaman {
    private String nama;
    private String jenis;
    private int gambar;

    public Tanaman(String nama, String jenis, int gambar) {
        this.nama = nama;
        this.jenis = jenis;
        this.gambar = gambar;
    }

    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public int getGambar() { return gambar; }
}
