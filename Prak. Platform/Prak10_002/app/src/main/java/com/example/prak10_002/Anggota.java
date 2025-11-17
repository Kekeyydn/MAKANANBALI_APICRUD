package com.example.prak10_002;

public class Anggota {
    private String nama;
    private String detail;
    private int foto;

    public Anggota(String nama, String detail, int foto) {
        this.nama = nama;
        this.detail = detail;
        this.foto = foto;
    }

    public String getNama() {
        return nama;
    }

    public String getDetail() {
        return detail;
    }

    public int getFoto() {
        return foto;
    }
}
