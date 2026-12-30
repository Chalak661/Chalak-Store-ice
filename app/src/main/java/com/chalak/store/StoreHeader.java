package com.chalak.store;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class StoreHeader {

    private StoreHeader() {
    }

    public static LinearLayout create(Context context, String title, String subtitle) {

        LinearLayout header = new LinearLayout(context);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setGravity(Gravity.CENTER);
        header.setPadding(20, 24, 20, 24);
        header.setLayoutDirection(LinearLayout.RTL);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Colors.CARD);
        background.setCornerRadius(24);
        background.setStroke(2, Colors.DARK_GOLD);

        header.setBackground(background);
        header.setElevation(6);

        TextView brand = new TextView(context);
        brand.setText("CHALAK STORE PRO");
        brand.setTextColor(Colors.GOLD);
        brand.setTextSize(14);
        brand.setTypeface(Typeface.DEFAULT_BOLD);
        brand.setGravity(Gravity.CENTER);

        TextView heading = new TextView(context);
        heading.setText(title);
        heading.setTextColor(Colors.WHITE);
        heading.setTextSize(25);
        heading.setTypeface(Typeface.DEFAULT_BOLD);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(0, 12, 0, 6);

        TextView detail = new TextView(context);
        detail.setText(subtitle);
        detail.setTextColor(Colors.GRAY);
        detail.setTextSize(16);
        detail.setGravity(Gravity.CENTER);

        header.addView(brand);
        header.addView(heading);
        header.addView(detail);

        return header;
    }
}
