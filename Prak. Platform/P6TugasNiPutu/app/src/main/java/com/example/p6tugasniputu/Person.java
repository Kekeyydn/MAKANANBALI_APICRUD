package com.example.p6tugasniputu;

import android.os.Parcel;
import android.os.Parcelable;

public class Person implements Parcelable {
    private String name;
    private String nim;
    private String address;
    private String hobby;
    private String citacita;

    public Person() {
    }

    protected Person(Parcel in) {
        name = in.readString();
        nim = in.readString();
        address = in.readString();
        hobby = in.readString();
        citacita = in.readString();
    }

    public static final Creator<Person> CREATOR = new Creator<Person>() {
        @Override
        public Person createFromParcel(Parcel in) {
            return new Person(in);
        }

        @Override
        public Person[] newArray(int size) {
            return new Person[size];
        }
    };

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    public String getCitacita() {
        return citacita;
    }

    public void setCitacita(String citacita) {
        this.citacita = citacita;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(nim);
        dest.writeString(address);
        dest.writeString(hobby);
        dest.writeString(citacita);
    }
}