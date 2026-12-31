
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    private final int BLACK = Color.rgb(13, 14, 18);
    private final int CARD = Color.rgb(29, 30, 37);
    private final int GOLD = Color.rgb(225, 180, 75);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.rgb(175, 175, 180);

    private LinearLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BLACK);
        getWindow().setNavigationBarColor(BLACK);

        ScrollView scrollView = new ScrollView(this);
        scrollView.setBackgroundColor(BLACK);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(18, 25, 18, 30);
        mainLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        scrollView.addView(mainLayout);
        setContentView(scrollView);

        createHeader();
        createWelcome();
        createStatistics();
        createSectionTitle();
        createMenu();
        createFooter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mainLayout != null) {
            refreshStatistics();
        }
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        drawable.setStroke(1, Color.rgb(75, 65, 45));
        return drawable;
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        t.setGravity(Gravity.CENTER);
        t.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return t;
    }

    private void createHeader() {
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(15, 15, 15, 15);
        header.setBackground(shape(CARD, 22));

        TextView logo = text("CS", 27, GOLD);
        logo.setBackground(shape(BLACK, 18));
        logo.setPadding(15, 12, 15, 12);

        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setPadding(15, 0, 0, 0);

        titles.addView(text("CHALAK STORE PRO", 19, GOLD));
        titles.addView(text("سیستەمی کۆگا و فرۆشگا", 15, WHITE));

        header.addView(logo);
        header.addView(titles);

        mainLayout.addView(header);
    }

    private void createWelcome() {
        TextView welcome = text("بەخێربێیت بۆ سیستەمی فرۆشگا", 23, WHITE);
        welcome.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        welcome.setPadding(5, 30, 5, 8);
        mainLayout.addView(welcome);

        TextView subtitle = text(
                "هەموو کارەکانی فرۆشگا لە یەک شوێن",
                15, GRAY
        );
        subtitle.setGravity(Gravity.RIGHT);
        subtitle.setPadding(5, 0, 5, 20);
        mainLayout.addView(subtitle);
    }

    private void createStatistics() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        row.addView(statCard(
                String.valueOf(StoreData.getProductCount(this)),
                "کۆی بەرهەم", GOLD),
                new LinearLayout.LayoutParams(0, 105, 1));

        row.addView(statCard(
                String.valueOf(StoreData.getSalesCount(this)),
                "فرۆشتن", WHITE),
                new LinearLayout.LayoutParams(0, 105, 1));

        mainLayout.addView(row);
    }

    private LinearLayout statCard(String number, String title, int color) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setBackground(shape(CARD, 18));
        card.setPadding(8, 10, 8, 10);

        TextView n = text(number, 27, color);
        TextView t = text(title, 14, WHITE);

        card.addView(n);
        card.addView(t);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -1);
        params.setMargins(5, 5, 5, 5);
        card.setLayoutParams(params);

        return card;
    }

    private void refreshStatistics() {
        if (mainLayout.getChildCount() > 2) {
            mainLayout.removeViewAt(2);
            createStatisticsAtPosition();
        }
    }

    private void createStatisticsAtPosition() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        row.addView(statCard(
                String.valueOf(StoreData.getProductCount(this)),
                "کۆی بەرهەم", GOLD),
                new LinearLayout.LayoutParams(0, 105, 1));

        row.addView(statCard(
                String.valueOf(StoreData.getSalesCount(this)),
                "فرۆشتن", WHITE),
                new LinearLayout.LayoutParams(0, 105, 1));

        mainLayout.addView(row, 2);
    }

    private void createSectionTitle() {
        TextView title = text("بەشە سەرەکییەکان", 21, GOLD);
        title.setGravity(Gravity.RIGHT);
        title.setPadding(5, 28, 5, 15);
        mainLayout.addView(title);
    }

    private void createMenu() {
        addMenuCard("فرۆشتن", "١", "تۆمارکردنی فرۆشتنی کاڵاکان");
        addMenuCard("کڕین", "٢", "تۆمارکردنی کڕینی کاڵا");
        addMenuCard("کۆگا و بەرهەمەکان", "٣", "بەڕێوەبردنی کاڵا و بڕی کۆگا");
        addMenuCard("کڕیاران", "٤", "زانیاری و حسابی کڕیاران");
        addMenuCard("پارە و حسابات", "٥", "بەڕێوەبردنی پارە و مامەڵەکان");
        addMenuCard("ڕاپۆرت و ئامار", "٦", "بینینی داهات و خەرجی");
        addMenuCard("ڕێکخستن", "٧", "ڕێکخستنی سیستەم");
    }

    private void addMenuCard(String title, String number, String description) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(15, 16, 15, 16);
        card.setBackground(shape(CARD, 20));
        card.setElevation(3);

        TextView icon = text(number, 25, GOLD);
        icon.setBackground(shape(BLACK, 15));
        icon.setPadding(17, 12, 17, 12);

        LinearLayout details = new LinearLayout(this);
        details.setOrientation(LinearLayout.VERTICAL);
        details.setPadding(15, 0, 0, 0);

        TextView name = text(title, 19, WHITE);
        name.setGravity(Gravity.RIGHT);

        TextView desc = text(description, 13, GRAY);
        desc.setGravity(Gravity.RIGHT);

        details.addView(name);
        details.addView(desc);

        card.addView(icon);
        card.addView(details);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 6, 0, 6);

        mainLayout.addView(card, params);

        card.setOnClickListener(v -> {
            if (title.equals("فرۆشتن")) {
                startActivity(new Intent(
                        MainActivity.this,
                        SalesActivity.class
                ));
            } else if (title.equals("کڕین")) {
                startActivity(new Intent(
                        MainActivity.this,
                        PurchaseActivity.class
                ));
            } else {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle(title)
                        .setMessage("ئەم بەشە هێشتا دروست نەکراوە.")
                        .setPositiveButton("باشە", null)
                        .show();
            }
        });
    }

    private void createFooter() {
        TextView footer = text(
                "CHALAK STORE PRO  |  VERSION 1.0",
                12, GOLD
        );
        footer.setPadding(5, 30, 5, 10);
        mainLayout.addView(footer);
    }
}
