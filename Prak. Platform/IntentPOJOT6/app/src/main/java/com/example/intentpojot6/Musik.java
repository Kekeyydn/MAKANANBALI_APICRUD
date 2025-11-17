package com.example.intentpojot6;

import java.io.Serializable;

public class Musik implements Serializable {
    private String judul;
    private String penyanyi;
    private String durasi;
    private String genre;
    private String youtubeUrl;

    public Musik(String judul, String penyanyi, String durasi, String genre, String youtubeUrl) {
        this.judul = judul;
        this.penyanyi = penyanyi;
        this.durasi = durasi;
        this.genre = genre;
        this.youtubeUrl = youtubeUrl;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenyanyi() {
        return penyanyi;
    }

    public String getDurasi() {
        return durasi;
    }

    public String getGenre() {
        return genre;
    }

    public String getYoutubeUrl() {
        return youtubeUrl;
    }
}
