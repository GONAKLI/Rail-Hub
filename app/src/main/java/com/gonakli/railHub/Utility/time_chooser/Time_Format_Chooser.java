package com.gonakli.railHub.Utility.time_chooser;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.widget.AppCompatButton;

import com.gonakli.railHub.R;
import com.gonakli.railHub.Utility.VibrationEffect.Get_Vibration;

public class Time_Format_Chooser {

    public static void getDialog(Context context) {
        SharedPreferences mySharedPref = context.getSharedPreferences("application_time_format", Context.MODE_PRIVATE);
        if (!mySharedPref.contains("timeFormat")) {
            SharedPreferences.Editor editor = mySharedPref.edit();
            editor.putInt("timeFormat", 12);
            editor.apply();
        } else {
            showDialog(context);
        }
    }

    public static void showDialog(Context context) {
        SharedPreferences timeSharedPreference = context.getSharedPreferences("application_time_format", Context.MODE_PRIVATE);
        int savedValue = timeSharedPreference.getInt("timeFormat", 12);
        Dialog dialog = new Dialog(context);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setContentView(R.layout.dialog_time_format_chooser);
        RadioButton timeFormat24 = dialog.findViewById(R.id.time_format_24);
        RadioButton timeFormat12 = dialog.findViewById(R.id.time_format_12);
        if(savedValue == 24) timeFormat24.setChecked(true);
        else if (savedValue == 12) timeFormat12.setChecked(true);
        RadioGroup radioGroupContainer = dialog.findViewById(R.id.radio_group_container);
        AppCompatButton saveButton = dialog.findViewById(R.id.btn_save);
        AppCompatButton closeButton = dialog.findViewById(R.id.btn_close);
        saveButton.setOnClickListener(v -> {
            int selectedRadioId = radioGroupContainer.getCheckedRadioButtonId();
            SharedPreferences.Editor editor = timeSharedPreference.edit();
            if (timeFormat24.getId() == selectedRadioId) {
                editor.putInt("timeFormat", 24);
            } else if (timeFormat12.getId() == selectedRadioId) {
                editor.putInt("timeFormat", 12);
            }
            editor.apply();
            produceVibration(85L, 75, context);
            dialog.dismiss();
        });
        closeButton.setOnClickListener(v -> {
            dialog.dismiss();
        });
        dialog.show();
    }

    private static void produceVibration(Long effectDuration, int amplitude, Context context) {
        Get_Vibration getVibration = new Get_Vibration();
        getVibration.getVibrationEffect(effectDuration, amplitude, context);
    }
}
