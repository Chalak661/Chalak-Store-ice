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

    public static LinearLayout create(Context context) {

        LinearLayout header = new LinearLayout(context);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setGravity(Gravity.CENTER);
        header.setPadding(20, 24, 20, 24);
        header.setLayoutDirection(LinearLayout.LAYOUT_DIRECTION_RTL);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Colors.CARD);
        background.setCornerRadius(22);
        background.setStroke(2, Colors.DARK_GOLD);

        header.setBackground(background);

        TextView title = new TextView(context);
        title.setText("چالاک ستۆر");
        title.setTextSize(27);
        title.setTextColor(Colors.GOLD);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(context);
        subtitle.setText("سیستەمی کۆگا و فرۆشگا");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Colors.WHITE);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 0);

        header.addView(title);
        header.addView(subtitle);

        return header;
    }
}
