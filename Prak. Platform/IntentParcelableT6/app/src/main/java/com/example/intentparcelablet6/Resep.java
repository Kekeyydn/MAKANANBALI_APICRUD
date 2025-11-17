package com.example.intentparcelablet6;

import android.os.Parcel;
import android.os.Parcelable;

public class Resep implements Parcelable {
    private String judul;
    private String bahan;
    private String langkah;
    private int fotoResep;

    public Resep(String judul, String bahan, String langkah, int fotoResep) {
        this.judul = judul;
        this.bahan = bahan;
        this.langkah = langkah;
        this.fotoResep = fotoResep;
    }

    protected Resep(Parcel in) {
        judul = in.readString();
        bahan = in.readString();
        langkah = in.readString();
        fotoResep = in.readInt();
    }

    public static final Creator<Resep> CREATOR = new Creator<Resep>() {
        @Override
        public Resep createFromParcel(Parcel in) {
            return new Resep(in);
        }

        @Override
        public Resep[] newArray(int size) {
            return new Resep[size];
        }
    };

    public String getJudul() {
        return judul;
    }

    public String getBahan() {
        return bahan;
    }

    public String getLangkah() {
        return langkah;
    }

    public int getFotoResep() {
        return fotoResep;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(judul);
        parcel.writeString(bahan);
        parcel.writeString(langkah);
        parcel.writeInt(fotoResep);
    }
}
