package com.gonakli.railHub.DB_WORK.baseDB;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.gonakli.railHub.DB_WORK.TableNames.PnrInformationTable;
import com.gonakli.railHub.DB_WORK.TableNames.PnrPassengerTable;
import com.gonakli.railHub.DB_WORK.TableNames.PnrSearchTable;
import com.gonakli.railHub.DB_WORK.TableNames.RecentSearchTable;
import com.gonakli.railHub.DB_WORK.TableNames.UserRouteHistoryTable;
import com.gonakli.railHub.enums.DatabaseName;

public class UserBaseDB extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = DatabaseName.USER_DB.name();
    private static int DATABASE_VERSION = 1;
    String PNR_BASE_TABLE_NAME = PnrSearchTable.TABLE_NAME;
    String TABLE_COLUMN_PNR_NUMBER = PnrSearchTable.TABLE_COLUMN_PNR_NUMBER;


    public UserBaseDB(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        createPNRTable(db);
        createRecentSearchTable(db);
        createRouteHistoryTable(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String query = "DROP DATABASE " + DATABASE_NAME + " IF EXISTS";
        db.execSQL(query);
    }

    private void createPNRTable(SQLiteDatabase db) {
        createPnrBase(db);
        createPnrPassenger(db);
        createPnrInformation(db);
    }

    private void createPnrBase(SQLiteDatabase db) {
        // variables
        String TABLE_COLUMN_DATE_OF_JOURNEY = PnrSearchTable.TABLE_COLUMN_DATE_OF_JOURNEY;
        String TABLE_COLUMN_TRAIN_START_DATE = PnrSearchTable.TABLE_COLUMN_TRAIN_START_DATE;
        String TABLE_COLUMN_TRAIN_NUMBER = PnrSearchTable.TABLE_COLUMN_TRAIN_NUMBER;
        String TABLE_COLUMN_TRAIN_NAME = PnrSearchTable.TABLE_COLUMN_TRAIN_NAME;
        String TABLE_COLUMN_SOURCE_STATION = PnrSearchTable.TABLE_COLUMN_SOURCE_STATION;
        String TABLE_COLUMN_DESTINATION_STATION = PnrSearchTable.TABLE_COLUMN_DESTINATION_STATION;
        String TABLE_COLUMN_RESERVATION_UPTO = PnrSearchTable.TABLE_COLUMN_RESERVATION_UPTO;
        String TABLE_COLUMN_BOARDING_POINT = PnrSearchTable.TABLE_COLUMN_BOARDING_POINT;
        String TABLE_COLUMN_JOURNEY_CLASS = PnrSearchTable.TABLE_COLUMN_JOURNEY_CLASS;
        String TABLE_COLUMN_NUMBER_OF_PASSENGER = PnrSearchTable.TABLE_COLUMN_NUMBER_OF_PASSENGER;
        String TABLE_COLUMN_BOOKING_FARE = PnrSearchTable.TABLE_COLUMN_BOOKING_FARE;
        String TABLE_COLUMN_TICKET_FARE = PnrSearchTable.TABLE_COLUMN_TICKET_FARE;
        String TABLE_COLUMN_QUOTA = PnrSearchTable.TABLE_COLUMN_QUOTA;
        String TABLE_COLUMN_BOOKING_DATE = PnrSearchTable.TABLE_COLUMN_BOOKING_DATE;
        String TABLE_COLUMN_TICKET_TYPE = PnrSearchTable.TABLE_COLUMN_TICKET_TYPE;
        String TABLE_COLUMN_CHART_STATUS = PnrSearchTable.TABLE_COLUMN_CHART_STATUS;
        String TABLE_COLUMN_LAST_UPDATED_AT = PnrSearchTable.TABLE_COLUMN_LAST_UPDATED_AT;

        // Code work
        String sqlQuery = String.format("CREATE TABLE IF NOT EXISTS %s " +
                        "(%s TEXT PRIMARY KEY, %s TEXT, %s TEXT, %s TEXT, %s TEXT, %s TEXT" +
                        ", %s TEXT, %s TEXT, %s TEXT, %s TEXT, %s TEXT, %s TEXT, %s TEXT, %s TEXT" +
                        ", %s TEXT, %s TEXT, %s TEXT, %s INTEGER)",
                PNR_BASE_TABLE_NAME, TABLE_COLUMN_PNR_NUMBER, TABLE_COLUMN_DATE_OF_JOURNEY,
                TABLE_COLUMN_TRAIN_START_DATE, TABLE_COLUMN_TRAIN_NUMBER, TABLE_COLUMN_TRAIN_NAME,
                TABLE_COLUMN_SOURCE_STATION, TABLE_COLUMN_DESTINATION_STATION, TABLE_COLUMN_RESERVATION_UPTO,
                TABLE_COLUMN_BOARDING_POINT, TABLE_COLUMN_JOURNEY_CLASS, TABLE_COLUMN_NUMBER_OF_PASSENGER,
                TABLE_COLUMN_BOOKING_FARE, TABLE_COLUMN_TICKET_FARE, TABLE_COLUMN_QUOTA, TABLE_COLUMN_BOOKING_DATE,
                TABLE_COLUMN_TICKET_TYPE, TABLE_COLUMN_CHART_STATUS, TABLE_COLUMN_LAST_UPDATED_AT);
        db.execSQL(sqlQuery);
    }

    private void createPnrPassenger(SQLiteDatabase db) {
        String PASS_TABLE_NAME = PnrPassengerTable.PASS_TABLE_NAME;
        String PASS_TABLE_COLUMN_passengerSerialNumber = PnrPassengerTable.PASS_TABLE_COLUMN_passengerSerialNumber;
        String PASS_TABLE_COLUMN_passengerBerthChoice = PnrPassengerTable.PASS_TABLE_COLUMN_passengerBerthChoice;
        String PASS_TABLE_COLUMN_passengerAge = PnrPassengerTable.PASS_TABLE_COLUMN_passengerAge;
        String PASS_TABLE_COLUMN_passengerNationality = PnrPassengerTable.PASS_TABLE_COLUMN_passengerNationality;
        String PASS_TABLE_COLUMN_bookingStatus = PnrPassengerTable.PASS_TABLE_COLUMN_bookingStatus;
        String PASS_TABLE_COLUMN_bookingCoachId = PnrPassengerTable.PASS_TABLE_COLUMN_bookingCoachId;
        String PASS_TABLE_COLUMN_bookingBerthNo = PnrPassengerTable.PASS_TABLE_COLUMN_bookingBerthNo;
        String PASS_TABLE_COLUMN_bookingBerthCode = PnrPassengerTable.PASS_TABLE_COLUMN_bookingBerthCode;
        String PASS_TABLE_COLUMN_bookingStatusDetails = PnrPassengerTable.PASS_TABLE_COLUMN_bookingStatusDetails;
        String PASS_TABLE_COLUMN_currentStatusIndex = PnrPassengerTable.PASS_TABLE_COLUMN_currentStatusIndex;
        String PASS_TABLE_COLUMN_currentStatus = PnrPassengerTable.PASS_TABLE_COLUMN_currentStatus;
        String PASS_TABLE_COLUMN_currentBerthNo = PnrPassengerTable.PASS_TABLE_COLUMN_currentBerthNo;
        String PASS_TABLE_COLUMN_currentStatusDetails = PnrPassengerTable.PASS_TABLE_COLUMN_currentStatusDetails;

        String sqlQueryForPassenger = String.format("CREATE TABLE IF NOT EXISTS %s" +
                        " (%s TEXT, %s TEXT,%s TEXT,%s TEXT,%s TEXT,%s TEXT,%s TEXT,%s TEXT,%s TEXT," +
                        "%s TEXT,%s TEXT,%s TEXT,%s TEXT,%s TEXT, FOREIGN KEY(%s) REFERENCES %s(%s) ON DELETE CASCADE)"
                , PASS_TABLE_NAME, TABLE_COLUMN_PNR_NUMBER, PASS_TABLE_COLUMN_passengerSerialNumber,
                PASS_TABLE_COLUMN_passengerBerthChoice, PASS_TABLE_COLUMN_passengerAge, PASS_TABLE_COLUMN_passengerNationality,
                PASS_TABLE_COLUMN_bookingStatus, PASS_TABLE_COLUMN_bookingCoachId, PASS_TABLE_COLUMN_bookingBerthNo,
                PASS_TABLE_COLUMN_bookingBerthCode, PASS_TABLE_COLUMN_bookingStatusDetails, PASS_TABLE_COLUMN_currentStatusIndex,
                PASS_TABLE_COLUMN_currentStatus, PASS_TABLE_COLUMN_currentBerthNo, PASS_TABLE_COLUMN_currentStatusDetails,
                TABLE_COLUMN_PNR_NUMBER, PNR_BASE_TABLE_NAME, TABLE_COLUMN_PNR_NUMBER);
        db.execSQL(sqlQueryForPassenger);
    }

    private void createPnrInformation(SQLiteDatabase db) {
        String INFO_TABLE_TABLE_NAME = PnrInformationTable.INFO_TABLE_TABLE_NAME;

        String INFO_TABLE_COLUMN_MESSAGE = PnrInformationTable.INFO_TABLE_COLUMN_MESSAGE;


        String sqlQueryForInformation = String.format("CREATE TABLE IF NOT EXISTS %s " +
                        "(%s TEXT, %s TEXT, FOREIGN KEY(%s) REFERENCES %s(%s) ON DELETE CASCADE )", INFO_TABLE_TABLE_NAME,
                TABLE_COLUMN_PNR_NUMBER, INFO_TABLE_COLUMN_MESSAGE, TABLE_COLUMN_PNR_NUMBER, PNR_BASE_TABLE_NAME, TABLE_COLUMN_PNR_NUMBER);
        db.execSQL(sqlQueryForInformation);

    }

    private void createRecentSearchTable(SQLiteDatabase db) {
        String TABLE_NAME = RecentSearchTable.TABLE_NAME;
        String TABLE_COLUMN_FROM_CODE = RecentSearchTable.TABLE_COLUMN_FROM_CODE;
        String TABLE_COLUMN_FROM_VALUE = RecentSearchTable.TABLE_COLUMN_FROM_VALUE;
        String TABLE_COLUMN_TO_CODE = RecentSearchTable.TABLE_COLUMN_TO_CODE;
        String TABLE_COLUMN_TO_VALUE = RecentSearchTable.TABLE_COLUMN_TO_VALUE;

        String sqlQuery = String.format("CREATE TABLE IF NOT EXISTS %s (" + "ID INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s TEXT, %s TEXT, %s TEXT ) ", TABLE_NAME, TABLE_COLUMN_FROM_CODE, TABLE_COLUMN_FROM_VALUE, TABLE_COLUMN_TO_CODE, TABLE_COLUMN_TO_VALUE);
        db.execSQL(sqlQuery);
    }

    private void createRouteHistoryTable(SQLiteDatabase db) {
        String TABLE_NAME = UserRouteHistoryTable.TABLE_NAME;
        String TABLE_COLUMN_TRAIN_NUMBER = UserRouteHistoryTable.TABLE_COLUMN_TRAIN_NUMBER;
        String TABLE_COLUMN_TRAIN_NAME = UserRouteHistoryTable.TABLE_COLUMN_TRAIN_NAME;
        String TABLE_COLUMN_SOURCE_STATION_CODE = UserRouteHistoryTable.TABLE_COLUMN_SOURCE_STATION_CODE;
        String TABLE_COLUMN_DESTINATION_STATION_CODE = UserRouteHistoryTable.TABLE_COLUMN_DESTINATION_STATION_CODE;
        String TABLE_COLUMN_ADDED_ON = UserRouteHistoryTable.TABLE_COLUMN_ADDED_ON;
        String TABLE_COLUMN_DAY_COUNT = UserRouteHistoryTable.TABLE_COLUMN_DAY_COUNT;
        String TABLE_COLUMN_UNIQUE_ID = UserRouteHistoryTable.TABLE_COLUMN_UNIQUE_ID;

        String sqlQuery = String.format("CREATE TABLE IF NOT EXISTS %s (" +
                        " %s text, %s text, %s text, %s text, %s text, %s INTEGER, %s text PRIMARY KEY)", TABLE_NAME, TABLE_COLUMN_TRAIN_NUMBER,
                TABLE_COLUMN_TRAIN_NAME, TABLE_COLUMN_SOURCE_STATION_CODE, TABLE_COLUMN_DESTINATION_STATION_CODE,
                TABLE_COLUMN_ADDED_ON, TABLE_COLUMN_DAY_COUNT, TABLE_COLUMN_UNIQUE_ID);

        db.execSQL(sqlQuery);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }
}
