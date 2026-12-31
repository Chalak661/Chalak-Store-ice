
package com.chalak.store;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class StoreStats {

    private StoreStats() {
    }

    public static GridLayout create(Context context) {

        GridLayout grid = new GridLayout(context);
        grid.setColumnCount(2);
        grid.setLayoutDirection(GridLayout.LAYOUT_DIRECTION_RTL);
        grid.setUseDefaultMargins(false);

        addStat(context, grid, "📦", "بەرهەمەکان",
                String.valueOf(StoreData.getProducts(context).length()), Colors.BLUE);

        addStat(context, grid, "🛒", "فرۆشتنەکان",
                String.valueOf(StoreData.getSales(context).length()), Colors.GREEN);

        addStat(context, grid, "📥", "کڕینەکان",
                String.valueOf(StoreData.getPurchases(context).length()), Colors.GOLD);

        addStat(context, grid, "👥", "کڕیاران",
                String.valueOf(StoreData.getCustomers(context).length()), Colors.LIGHT_GOLD);

        return grid;
    }

    private static void addStat(
            Context context,
            GridLayout grid,
            String icon,
            String title,
            String value,
            int accent
    ) {

        LinearLayout card = new LinearLayout(context);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(12, 18, 12, 18);
        card.setLayoutDirection(LinearLayout.LAYOUT_DIRECTION_RTL);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Colors.CARD);
        background.setCornerRadius(20);
        background.setStroke(2, Colors.DARK_GOLD);

        card.setBackground(background);
        card.setElevation(4);

        TextView iconView = new TextView(context);
        iconView.setText(icon);
        iconView.setTextSize(28);
        iconView.setGravity(Gravity.CENTER);

        TextView valueView = new TextView(context);
        valueView.setText(value);
        valueView.setTextSize(27);
        valueView.setTextColor(accent);
        valueView.setTypeface(Typeface.DEFAULT_BOLD);
        valueView.setGravity(Gravity.CENTER);
        valueView.setPadding(0, 8, 0, 4);

        TextView titleView = new TextView(context);
        titleView.setText(title);
        titleView.setTextSize(15);
        titleView.setTextColor(Colors.WHITE);
        titleView.setTypeface(Typeface.DEFAULT_BOLD);
        titleView.setGravity(Gravity.CENTER);

        card.addView(iconView);
        card.addView(valueView);
        card.addView(titleView);

        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = 0;
        params.height = GridLayout.LayoutParams.WRAP_CONTENT;
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        params.setMargins(6, 6, 6, 6);

        grid.addView(card, params);
    }
}
