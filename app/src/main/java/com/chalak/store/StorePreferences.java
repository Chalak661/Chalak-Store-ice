package com.chalak.store;

import android.content.Context;
import android.content.SharedPreferences;

public final class StorePreferences {

    private static final String PREFS_NAME = "ChalakStoreSettings";

    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_NOTIFICATIONS = "notifications";
    private static final String KEY_CURRENCY = "currency";
    private static final String KEY_SOUND = "sound";
    private static final String KEY_DARK_MODE = "dark_mode";

    private StorePreferences() {
    }

    private static SharedPreferences getPrefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
        );
    }

    public static void setLanguage(Context context, String language) {
        getPrefs(context).edit()
                .putString(KEY_LANGUAGE, language)
                .apply();
    }

    public static String getLanguage(Context context) {
        return getPrefs(context).getString(KEY_LANGUAGE, "ku");
    }

    public static void setNotifications(Context context, boolean enabled) {
        getPrefs(context).edit()
                .putBoolean(KEY_NOTIFICATIONS, enabled)
                .apply();
    }

    public static boolean areNotificationsEnabled(Context context) {
        return getPrefs(context).getBoolean(KEY_NOTIFICATIONS, true);
    }

    public static void setCurrency(Context context, String currency) {
        getPrefs(context).edit()
                .putString(KEY_CURRENCY, currency)
                .apply();
    }

    public static String getCurrency(Context context) {
        return getPrefs(context).getString(KEY_CURRENCY, "IQD");
    }

    public static void setSound(Context context, boolean enabled) {
        getPrefs(context).edit()
                .putBoolean(KEY_SOUND, enabled)
                .apply();
    }

    public static boolean isSoundEnabled(Context context) {
        return getPrefs(context).getBoolean(KEY_SOUND, true);
    }

    public static void setDarkMode(Context context, boolean enabled) {
        getPrefs(context).edit()
                .putBoolean(KEY_DARK_MODE, enabled)
                .apply();
    }

    public static boolean isDarkModeEnabled(Context context) {
        return getPrefs(context).getBoolean(KEY_DARK_MODE, true);
    }

    public static void reset(Context context) {
        getPrefs(context).edit().clear().apply();
    }
}
