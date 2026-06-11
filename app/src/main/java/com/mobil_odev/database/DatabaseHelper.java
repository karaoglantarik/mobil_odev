package com.mobil_odev.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;

import com.mobil_odev.model.History;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "weather.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE history(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "city TEXT," +
                        "temperature TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS history");
        onCreate(db);
    }

    public void insertWeather(String city,
                              String temp){

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put("city", city);
        values.put("temperature", temp);

        db.insert("history",
                null,
                values);
    }

    public ArrayList<History> getAllHistory(){

        ArrayList<History> list = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM history",
                        null
                );

        while(cursor.moveToNext()){

            int id =
                    cursor.getInt(0);

            String city =
                    cursor.getString(1);

            String temp =
                    cursor.getString(2);

            list.add(
                    new History(
                            id,
                            city,
                            temp
                    )
            );
        }

        cursor.close();

        return list;
    }
}

