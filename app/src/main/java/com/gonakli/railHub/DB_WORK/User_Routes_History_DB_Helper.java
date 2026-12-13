package com.gonakli.railHub.DB_WORK;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.gonakli.railHub.DB_WORK.baseDB.UserBaseDB;
import com.gonakli.railHub.Pojo_Classes.User_History_Structure;
import com.gonakli.railHub.builders.UserHistoryBuilder;
import com.gonakli.railHub.enums.DatabaseName;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class User_Routes_History_DB_Helper {
    private final String TABLE_NAME = "History";
    private final String TABLE_COLUMN_TRAIN_NUMBER = "trainNumber";
    private final String TABLE_COLUMN_TRAIN_NAME = "trainName";
    private final String TABLE_COLUMN_SOURCE_STATION_CODE = "sourceCode";
    private final String TABLE_COLUMN_DESTINATION_STATION_CODE = "destinationCode";
    private final String TABLE_COLUMN_ADDED_ON = "addedOn";
    private final String TABLE_COLUMN_DAY_COUNT = "dayCount";
    private final String TABLE_COLUMN_UNIQUE_ID = "id";
    private final UserBaseDB userBaseDB;

    public User_Routes_History_DB_Helper(@Nullable Context context) {
        userBaseDB = new UserBaseDB(context);
    }
    public void addHistoryInDB(User_History_Structure historyStructure) {
        SQLiteDatabase db = userBaseDB.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TABLE_COLUMN_TRAIN_NUMBER, historyStructure.getTrainNumber());
        values.put(TABLE_COLUMN_TRAIN_NAME, historyStructure.getTrainName());
        values.put(TABLE_COLUMN_SOURCE_STATION_CODE, historyStructure.getTrainSource());
        values.put(TABLE_COLUMN_DESTINATION_STATION_CODE, historyStructure.getTrainDestination());
        values.put(TABLE_COLUMN_DAY_COUNT, historyStructure.getDayCount());
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        values.put(TABLE_COLUMN_ADDED_ON, currentDate);
        String id = historyStructure.getTrainNumber() + historyStructure.getTrainSource() + historyStructure.getTrainDestination();
        values.put(TABLE_COLUMN_UNIQUE_ID, id);
        db.insertWithOnConflict(TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public ArrayList<User_History_Structure> getHistory() {
        ArrayList<User_History_Structure> history = new ArrayList<>();
        SQLiteDatabase db = userBaseDB.getReadableDatabase();
        String sqlQuery = String.format("SELECT * FROM %s ORDER BY %s DESC LIMIT 10", TABLE_NAME, TABLE_COLUMN_ADDED_ON);
        Cursor cursor = db.rawQuery(sqlQuery, null);
        while (cursor.moveToNext()) {
            String trainNumber = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_TRAIN_NUMBER));
            String trainName = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_TRAIN_NAME));
            String sourceCode = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_SOURCE_STATION_CODE));
            String destinationCode = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_DESTINATION_STATION_CODE));
            int dayCount = cursor.getInt(cursor.getColumnIndexOrThrow(TABLE_COLUMN_DAY_COUNT));
            User_History_Structure historyStructure = UserHistoryBuilder.builder()
                    .withTrainNumber(trainNumber)
                    .withTrainName(trainName)
                    .withTrainSource(sourceCode)
                    .withTrainDestination(destinationCode)
                    .withTrainDayCount(dayCount)
                    .build();
            history.add(historyStructure);
        }
        db.close();
        cursor.close();
        return history;
    }

    public void deleteHistory() {
        SQLiteDatabase db = userBaseDB.getWritableDatabase();
        db.delete(TABLE_NAME, null, null);
    }

    public void updateHistory(String trainNumber, String fromStationCode, String toStationCode) {
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        String sqlQuery = String.format("UPDATE %S SET %s = \"%s\" WHERE %s = \"%s\" AND %s = \"%s\" AND %s = \"%s\"",
                TABLE_NAME, TABLE_COLUMN_ADDED_ON, currentDate, TABLE_COLUMN_TRAIN_NUMBER, trainNumber, TABLE_COLUMN_SOURCE_STATION_CODE,
                fromStationCode, TABLE_COLUMN_DESTINATION_STATION_CODE, toStationCode);

        try (SQLiteDatabase db = userBaseDB.getWritableDatabase()) {
            db.execSQL(sqlQuery);
        }
    }
}
