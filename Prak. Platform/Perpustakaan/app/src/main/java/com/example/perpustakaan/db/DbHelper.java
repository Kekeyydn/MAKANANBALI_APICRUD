package com.example.perpustakaan.db;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.perpustakaan.model.Borrow;
import java.util.ArrayList;

public class DbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "librarydb";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_BORROW = "borrow";

    private static final String KEY_ID = "id";
    private static final String KEY_NAMA = "nama_peminjam";
    private static final String KEY_JUDUL = "judul_buku";
    private static final String KEY_TGL = "tanggal_pinjam";
    private static final String KEY_STATUS = "status";

    private static final String CREATE_TABLE_BORROW =
            "CREATE TABLE " + TABLE_BORROW + " (" +
                    KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    KEY_NAMA + " TEXT, " +
                    KEY_JUDUL + " TEXT, " +
                    KEY_TGL + " TEXT, " +
                    KEY_STATUS + " TEXT);";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_BORROW);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BORROW);
        onCreate(db);
    }

    public long addBorrow(String nama, String judul, String tanggal, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAMA, nama);
        values.put(KEY_JUDUL, judul);
        values.put(KEY_TGL, tanggal);
        values.put(KEY_STATUS, status);
        long id = db.insert(TABLE_BORROW, null, values);
        db.close();
        return id;
    }

    public ArrayList<Borrow> getAllBorrows() {
        ArrayList<Borrow> list = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BORROW + " ORDER BY " + KEY_ID + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(selectQuery, null);
        if (c.moveToFirst()) {
            do {
                Borrow b = new Borrow();
                b.setId(c.getInt(c.getColumnIndexOrThrow(KEY_ID)));
                b.setNamaPeminjam(c.getString(c.getColumnIndexOrThrow(KEY_NAMA)));
                b.setJudulBuku(c.getString(c.getColumnIndexOrThrow(KEY_JUDUL)));
                b.setTanggalPinjam(c.getString(c.getColumnIndexOrThrow(KEY_TGL)));
                b.setStatus(c.getString(c.getColumnIndexOrThrow(KEY_STATUS)));
                list.add(b);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    public int updateBorrow(int id, String nama, String judul, String tanggal, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAMA, nama);
        values.put(KEY_JUDUL, judul);
        values.put(KEY_TGL, tanggal);
        values.put(KEY_STATUS, status);
        int rows = db.update(TABLE_BORROW, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public void deleteBorrow(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BORROW, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}
