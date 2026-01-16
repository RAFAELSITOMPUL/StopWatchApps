package com.example.stopwatchapps.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.stopwatchapps.databasehelper.DatabaseHelper;
import java.util.ArrayList;
import java.util.List;

public class StudySessionDao {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public StudySessionDao(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public void open() {
        database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    public void insertSession(String type, long duration, String label) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_TYPE, type);
        values.put(DatabaseHelper.COLUMN_DURATION, duration);
        values.put(DatabaseHelper.COLUMN_TIMESTAMP, System.currentTimeMillis());
        values.put(DatabaseHelper.COLUMN_LABEL, label);
        database.insert(DatabaseHelper.TABLE_HISTORY, null, values);
    }

    public Cursor getAllSessions() {
        return database.query(DatabaseHelper.TABLE_HISTORY, null, null, null, null, null, DatabaseHelper.COLUMN_TIMESTAMP + " DESC");
    }

    public long getTotalStudyTimeToday() {
        long startOfDay = getStartOfDay();
        String query = "SELECT SUM(" + DatabaseHelper.COLUMN_DURATION + ") FROM " + DatabaseHelper.TABLE_HISTORY 
                     + " WHERE " + DatabaseHelper.COLUMN_TIMESTAMP + " >= ?";
        Cursor cursor = database.rawQuery(query, new String[]{String.valueOf(startOfDay)});
        long total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getLong(0);
        }
        cursor.close();
        return total;
    }

    private long getStartOfDay() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0);
        calendar.set(java.util.Calendar.MINUTE, 0);
        calendar.set(java.util.Calendar.SECOND, 0);
        calendar.set(java.util.Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }
}
