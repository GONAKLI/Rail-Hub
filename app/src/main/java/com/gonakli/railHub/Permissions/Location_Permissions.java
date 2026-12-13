package com.gonakli.railHub.Permissions;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.Settings;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import com.gonakli.railHub.R;

public class Location_Permissions {
    Activity activity;
    public static final int fgRequestCode = 10;
    public static final int bgRequestCode = 15;
    Dialog dialog;
    String backgroundPermission = Manifest.permission.ACCESS_BACKGROUND_LOCATION;
    String fineLocationPermission = Manifest.permission.ACCESS_FINE_LOCATION;
    String coarseLocationPermission = Manifest.permission.ACCESS_COARSE_LOCATION;
    String[] foregroundPermissions = {fineLocationPermission, coarseLocationPermission};
    String[] backgroundPermissions = {backgroundPermission};


    public Location_Permissions(Activity activity) {
        this.activity = activity;
    }

    public boolean checkPermission() {
        return isForegroundGranted(activity) || isBackgroundGranted(activity);
    }

    public void showSettingDialog() {
        dialog = new Dialog(activity);
        dialog.setContentView(R.layout.location_permission_dialog);
        dialog.setCanceledOnTouchOutside(false);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        ImageButton crossIcon = dialog.findViewById(R.id.locationPermissionDialogueCross);
        Button enablePermissionBtn = dialog.findViewById(R.id.locationPermissionDialogueEnableLocation);
        crossIcon.setOnClickListener(v -> {
            dialog.dismiss();
            Toast.makeText(activity, "Location Permission denied !!", Toast.LENGTH_SHORT).show();

        });
        enablePermissionBtn.setOnClickListener(v -> {
            Intent iSettings = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            iSettings.setData(Uri.fromParts("package", activity.getPackageName(), null));
            activity.startActivity(iSettings);
            dialog.dismiss();
        });
        dialog.show();
    }

    public void handlePermissionResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == fgRequestCode) {
            boolean isAllForegroundGranted = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    showSettingDialog();
                    isAllForegroundGranted = false;
                    break;
                }
            }
            if (isAllForegroundGranted) {
                getBackgroundPermissions(activity);
            }
        } else if (requestCode == bgRequestCode) {
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    showSettingDialog();
                }
            }
        }
    }

    public boolean isForegroundGranted(Activity activity) {
        boolean isFineEnabled = ActivityCompat.checkSelfPermission(activity, fineLocationPermission) == PackageManager.PERMISSION_GRANTED;
        boolean isCoarseEnabled = ActivityCompat.checkSelfPermission(activity, coarseLocationPermission) == PackageManager.PERMISSION_GRANTED;
        return isFineEnabled || isCoarseEnabled;
    }

    public boolean isBackgroundGranted(Activity activity) {
        return ActivityCompat.checkSelfPermission(activity, backgroundPermission) == PackageManager.PERMISSION_GRANTED;
    }

    public void getForegroundPermissions(Activity activity) {
        if (!isForegroundGranted(activity)) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, fineLocationPermission) && ActivityCompat.shouldShowRequestPermissionRationale(activity, coarseLocationPermission)) {
                showSettingDialog();

            } else {
                ActivityCompat.requestPermissions(activity, foregroundPermissions, fgRequestCode);
            }

        }

    }

    public void getBackgroundPermissions(Activity activity) {
        if (!isBackgroundGranted(activity)) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, backgroundPermission)) {
                showSettingDialog();
            } else {
                ActivityCompat.requestPermissions(activity, backgroundPermissions, bgRequestCode);

            }
        }
    }


}