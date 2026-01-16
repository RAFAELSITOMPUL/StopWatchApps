package com.example.stopwatchapps.databasehelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "stopwatch_timer.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    public static final String TABLE_HISTORY = "time_history";

    // Column names
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TYPE = "type"; // "STOPWATCH" or "TIMER"
    public static final String COLUMN_DURATION = "duration"; // in milliseconds
    public static final String COLUMN_TIMESTAMP = "timestamp";
    public static final String COLUMN_LABEL = "label";

    private static final String CREATE_TABLE_HISTORY = "CREATE TABLE " + TABLE_HISTORY + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_TYPE + " TEXT,"
            + COLUMN_DURATION + " INTEGER,"
            + COLUMN_TIMESTAMP + " INTEGER,"
            + COLUMN_LABEL + " TEXT"
            + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_HISTORY);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HISTORY);
        onCreate(db);
    }
}