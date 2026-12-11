package com.gonakli.railHub.Utility.DateAndTimeRelated;

import android.util.Log;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Time_Tense {

    public static int check_Train_Time_Tense(String scheduleTime, String actualTime, int currentTimeSelected) {
        /*
            -1 = train time se pehle aa gyi h
             0 = train bilkul exact time pe aayi h
             1 = train late aayi h
        
         */
        Log.d("checkTime", "scheduledTime: " + scheduleTime);
        Log.d("checkTime", "actualTime: " + actualTime);

        if (scheduleTime.contains("pm") && actualTime.contains("am")) {
            return -1;
        } else if (scheduleTime.contains("am") && actualTime.contains("pm")) {
            return 1;
        }

        DateTimeFormatter dateTimeFormatter = null;
        if (currentTimeSelected == 24) {
            dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        } else if (currentTimeSelected == 12) {
            dateTimeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
        }
        if (dateTimeFormatter == null) return 0;

        LocalTime scheduleT = LocalTime.parse(scheduleTime, dateTimeFormatter);
        LocalTime actualT = LocalTime.parse(actualTime, dateTimeFormatter);

        if (actualT.isAfter(scheduleT)) {
            return 1;
        } else if (actualT.isBefore(scheduleT)) {
            return -1;
        } else {
            return 0;
        }
    }
}
