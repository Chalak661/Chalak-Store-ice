package com.chalak.store;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public final class StoreCurrency {

    private StoreCurrency() {
    }

    public static String format(double amount) {

        DecimalFormatSymbols symbols =
                new DecimalFormatSymbols(Locale.US);

        DecimalFormat formatter =
                new DecimalFormat("#,##0.##", symbols);

        return formatter.format(amount) + " د.ع";
    }

    public static String format(long amount) {
        return format((double) amount);
    }

    public static String label() {
        return "دیناری عێراقی (IQD)";
    }
}
