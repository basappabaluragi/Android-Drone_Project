package com.example.dronefleet.utils;

import com.example.dronefleet.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DroneUtils {

    /**
     * Get the battery status label based on battery percentage.
     * Rules: Battery > 50% -> Healthy, 20-50% -> Warning, < 20% -> Critical
     */
    public static String getBatteryStatusLabel(int battery) {
        if (battery > 50) {
            return "Healthy";
        } else if (battery >= 20) {
            return "Warning";
        } else {
            return "Critical";
        }
    }

    /**
     * Get the battery status color resource ID.
     */
    public static int getBatteryColorRes(int battery) {
        if (battery > 50) {
            return R.color.battery_healthy;
        } else if (battery >= 20) {
            return R.color.battery_warning;
        } else {
            return R.color.battery_critical;
        }
    }

    /**
     * Format altitude to standard string.
     */
    public static String formatAltitude(int altitude) {
        return altitude + " m";
    }

    /**
     * Format speed to standard string.
     */
    public static String formatSpeed(int speed) {
        return speed + " km/h";
    }

    /**
     * Format last updated timestamp.
     */
    public static String formatLastUpdated(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }
}
