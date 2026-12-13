package com.gonakli.railHub.StartupPermissions;

import android.app.Activity;

import com.gonakli.railHub.Permissions.Location_Permissions;
public class StartupLocationPermission {
    public void getStartupLocationPermission(Activity activity) {
        Location_Permissions locationPermissions = new Location_Permissions(activity);
        if (!locationPermissions.isForegroundGranted(activity)) {
            locationPermissions.getForegroundPermissions(activity);
        }
        if (!locationPermissions.isBackgroundGranted(activity) && locationPermissions.isForegroundGranted(activity)) {
            locationPermissions.getBackgroundPermissions(activity);
        }
    }
}
