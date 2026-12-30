package com.chalak.store;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class StoreDate {

    private StoreDate() {
    }

    public static String today() {
        return new SimpleDateFormat(
                "yyyy/MM/dd",
                Locale.US
        ).format(new Date());
    }

    public static String currentTime() {
        return new SimpleDateFormat(
                "hh:mm a",
                Locale.US
        ).format(new Date());
    }

    public static String now() {
        return today() + " - " + currentTime();
    }

    public static String format(Date date) {
        if (date == null) {
            return "";
        }

        return new SimpleDateFormat(
                "yyyy/MM/dd - hh:mm a",
                Locale.US
        ).format(date);
    }
}
