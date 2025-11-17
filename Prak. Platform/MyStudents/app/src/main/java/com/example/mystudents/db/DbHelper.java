package com.example.mystudents.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.Arrays;

import com.example.mystudents.model.Student;

public class DbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "dbsiakad";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_STD = "students";
    private static final String KEY_ID = "id";
    private static final String KEY_NAME = "name";
    private static final String KEY_NIM = "nim";

    private static final String CREATE_TABLE_STUDENTS =
            "CREATE TABLE " + TABLE_STD + " (" +
                    KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    KEY_NAME + " TEXT, " +
                    KEY_NIM + " TEXT);";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_STUDENTS);
        Log.d("DBHelper", "Database created with table: " + TABLE_STD);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STD);
        onCreate(db);
        Log.d("DBHelper", "Database upgraded to version: " + newVersion);
    }

    public long addUserDetail(String nim, String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, name);
        values.put(KEY_NIM, nim);
        long insert = db.insert(TABLE_STD, null, values);
        db.close();
        return insert;
    }

    public ArrayList<Student> getAllUsers() {
        ArrayList<Student> userModelArrayList = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_STD;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(selectQuery, null);

        Log.d("DBHelper", "Columns in table: " + Arrays.toString(c.getColumnNames()));

        if (c.moveToFirst()) {
            do {
                Student std = new Student();

                int idIndex = c.getColumnIndex(KEY_ID);
                int nameIndex = c.getColumnIndex(KEY_NAME);
                int nimIndex = c.getColumnIndex(KEY_NIM);

                if (idIndex >= 0) std.setId(c.getInt(idIndex));
                if (nameIndex >= 0) std.setName(c.getString(nameIndex));
                if (nimIndex >= 0) std.setNim(c.getString(nimIndex));

                userModelArrayList.add(std);
            } while (c.moveToNext());
        }

        c.close();
        db.close();
        return userModelArrayList;
    }

    public void deleteUser(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_STD, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public int updateUser(int id, String nim, String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAME, name);
        values.put(KEY_NIM, nim);
        int rows = db.update(TABLE_STD, values, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }
}
