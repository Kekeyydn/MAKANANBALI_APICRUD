package com.example.kelompokproject.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.kelompokproject.model.Anggota;

import java.util.ArrayList;

public class DbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "kelompokproject";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_ANGGOTA = "anggota";

    private static final String KEY_ID = "id";
    private static final String KEY_NAMA = "nama";
    private static final String KEY_NIM = "nim";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_KELOMPOK = "kelompok";
    private static final String KEY_APLIKASI = "aplikasi";

    private static final String CREATE_TABLE_ANGGOTA = "CREATE TABLE " + TABLE_ANGGOTA + " ("
            + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + KEY_NAMA + " TEXT, "
            + KEY_NIM + " TEXT, "
            + KEY_EMAIL + " TEXT, "
            + KEY_KELOMPOK + " TEXT, "
            + KEY_APLIKASI + " TEXT );";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_ANGGOTA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ANGGOTA);
        onCreate(db);
    }

    public long addAnggota(String nama, String nim, String email, String kelompok, String aplikasi) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAMA, nama);
        values.put(KEY_NIM, nim);
        values.put(KEY_EMAIL, email);
        values.put(KEY_KELOMPOK, kelompok);
        values.put(KEY_APLIKASI, aplikasi);
        return db.insert(TABLE_ANGGOTA, null, values);
    }

    public ArrayList<Anggota> getAllAnggota() {
        ArrayList<Anggota> anggotaList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_ANGGOTA;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(selectQuery, null);

        if (c.moveToFirst()) {
            do {
                Anggota anggota = new Anggota();
                anggota.setId(c.getInt(c.getColumnIndexOrThrow(KEY_ID)));
                anggota.setNama(c.getString(c.getColumnIndexOrThrow(KEY_NAMA)));
                anggota.setNim(c.getString(c.getColumnIndexOrThrow(KEY_NIM)));
                anggota.setEmail(c.getString(c.getColumnIndexOrThrow(KEY_EMAIL)));
                anggota.setKelompok(c.getString(c.getColumnIndexOrThrow(KEY_KELOMPOK)));
                anggota.setAplikasi(c.getString(c.getColumnIndexOrThrow(KEY_APLIKASI)));
                anggotaList.add(anggota);
            } while (c.moveToNext());
        }
        return anggotaList;
    }

    public void deleteAnggota(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_ANGGOTA, KEY_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public int updateAnggota(int id, String nama, String nim, String email, String kelompok, String aplikasi) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAMA, nama);
        values.put(KEY_NIM, nim);
        values.put(KEY_EMAIL, email);
        values.put(KEY_KELOMPOK, kelompok);
        values.put(KEY_APLIKASI, aplikasi);
        return db.update(TABLE_ANGGOTA, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
