package com.chalak.store;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

public final class StoreButton {

    private StoreButton() {
        // Prevent creating an object.
    }

    public static TextView create(
            Context context,
            String title,
            View.OnClickListener listener
    ) {

        TextView button = new TextView(context);

        button.setText(title);
        button.setTextSize(18);
        button.setTextColor(Colors.BLACK);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setGravity(Gravity.CENTER);

        button.setPadding(18, 16, 18, 16);
        button.setMinHeight(56);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Colors.GOLD);
        background.setCornerRadius(18);

        button.setBackground(background);

        button.setClickable(true);
        button.setFocusable(true);

        if (listener != null) {
            button.setOnClickListener(listener);
        }

        return button;
    }
}
