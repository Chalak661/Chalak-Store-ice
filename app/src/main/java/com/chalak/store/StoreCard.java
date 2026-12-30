package com.chalak.store;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class StoreCard {

    private StoreCard() {
    }

    public static LinearLayout create(
            Context context,
            String number,
            String title,
            String description,
            View.OnClickListener listener
    ) {

        LinearLayout card = new LinearLayout(context);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(18, 18, 18, 18);
        card.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        card.setBackground(background(Colors.CARD, 22));
        card.setElevation(5);

        TextView icon = new TextView(context);
        icon.setText(number);
        icon.setTextSize(25);
        icon.setTextColor(Colors.GOLD);
        icon.setTypeface(Typeface.DEFAULT_BOLD);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(background(Colors.BLACK, 16));
        icon.setPadding(18, 12, 18, 12);

        LinearLayout details = new LinearLayout(context);
        details.setOrientation(LinearLayout.VERTICAL);
        details.setPadding(16, 0, 0, 0);
        details.setGravity(Gravity.CENTER_VERTICAL);

        TextView name = new TextView(context);
        name.setText(title);
        name.setTextSize(19);
        name.setTextColor(Colors.WHITE);
        name.setTypeface(Typeface.DEFAULT_BOLD);
        name.setGravity(Gravity.RIGHT);

        TextView info = new TextView(context);
        info.setText(description);
        info.setTextSize(13);
        info.setTextColor(Colors.GRAY);
        info.setPadding(0, 6, 0, 0);
        info.setGravity(Gravity.RIGHT);

        details.addView(name);
        details.addView(info);

        card.addView(icon);
        card.addView(details);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 7, 0, 7);
        card.setLayoutParams(params);

        if (listener != null) {
            card.setClickable(true);
            card.setFocusable(true);
            card.setOnClickListener(listener);
        }

        return card;
    }

    private static GradientDrawable background(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        drawable.setStroke(1, Colors.DARK_GOLD);
        return drawable;
    }
}
