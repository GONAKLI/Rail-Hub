package com.gonakli.railHub.DB_WORK;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.gonakli.railHub.DB_WORK.baseDB.UserBaseDB;
import com.gonakli.railHub.Pojo_Classes.Input_Field_Last_Search_Structure;
import com.gonakli.railHub.builders.LastSearchBuilder;
import com.gonakli.railHub.enums.DatabaseName;

public class Input_Field_Last_Search_DB_Helper {
    private final String TABLE_NAME = "Recent_Search";
    private final String TABLE_COLUMN_FROM_CODE = "fromCode";
    private final String TABLE_COLUMN_FROM_VALUE = "fromValue";
    private final String TABLE_COLUMN_TO_CODE = "toCode";
    private final String TABLE_COLUMN_TO_VALUE = "toValue";
    private UserBaseDB userBaseDB;

    public Input_Field_Last_Search_DB_Helper(Context context) {
        userBaseDB = new UserBaseDB(context);
    }

    public void insertRecentFieldDataInDB(Input_Field_Last_Search_Structure obj) {
        try (SQLiteDatabase db = userBaseDB.getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put(TABLE_COLUMN_FROM_CODE, obj.getFromCode());
            values.put(TABLE_COLUMN_FROM_VALUE, obj.getFromValue());
            values.put(TABLE_COLUMN_TO_CODE, obj.getToCode());
            values.put(TABLE_COLUMN_TO_VALUE, obj.getToValue());
            db.insertOrThrow(TABLE_NAME, null, values);
        }
    }

    public Input_Field_Last_Search_Structure getRecentFieldData() {
        String sqlQuery = "SELECT * FROM " + TABLE_NAME + " ORDER BY ID DESC LIMIT 1";
        try (SQLiteDatabase db = userBaseDB.getReadableDatabase();
             Cursor cursor = db.rawQuery(sqlQuery, null)) {
            if (cursor.moveToFirst()) {
                String fCode = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_FROM_CODE));
                String fValue = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_FROM_VALUE));
                String tCode = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_TO_CODE));
                String tValue = cursor.getString(cursor.getColumnIndexOrThrow(TABLE_COLUMN_TO_VALUE));
                return LastSearchBuilder.builder()
                        .withFromCode(fCode)
                        .withFromValue(fValue)
                        .withToCode(tCode)
                        .withToValue(tValue)
                        .build();
            }
            return null;
        }
    }
}
