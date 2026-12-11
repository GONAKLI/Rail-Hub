package com.gonakli.railHub.Utility.DateAndTimeRelated;

import android.util.Log;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;

public class Time_Converter {
    public static String getTimeIn12HourFormat(String time24) {
        String timeIn12Hours = null;
        try {
            SimpleDateFormat sdf24 = new SimpleDateFormat("HH:mm", Locale.getDefault());
            Date date = sdf24.parse(time24);
            SimpleDateFormat sdf12 = new SimpleDateFormat("hh:mm a", Locale.getDefault());
            timeIn12Hours = sdf12.format(date);
            return timeIn12Hours;

        } catch (ParseException e) {
            timeIn12Hours = time24;
            Log.d("errorIn12", "giveMe_HH_MM: error in time conversion " + e.getMessage());
        }
        return time24;

    }

    public static String getTimeIn24HoursFormat(String time) {
        // example:- time = 12:05 am;
        String timeIn24 = null;
        try {
            SimpleDateFormat simpleDateFormat12 = new SimpleDateFormat("hh:mm a", Locale.getDefault());
            Date date = simpleDateFormat12.parse(time);
            SimpleDateFormat simpleDateFormat24 = new SimpleDateFormat("HH:mm", Locale.getDefault());
            timeIn24 = simpleDateFormat24.format(date);
            return timeIn24;
        } catch (ParseException px) {
            Log.e("error", "getTimeIn24HoursFormat: " + px.getMessage());
        }
        return time;
    }

    public static long getTimeInMillis(String dateAndTime) {
        LocalDate date = LocalDate.parse(dateAndTime);
        long timeInMillis = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        return timeInMillis;
    }
}
