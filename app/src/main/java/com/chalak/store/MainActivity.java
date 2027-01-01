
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

    private final int BLACK = Color.rgb(12, 13, 17);
    private final int CARD = Color.rgb(27, 28, 35);
    private final int CARD2 = Color.rgb(35, 35, 42);
    private final int GOLD = Color.rgb(232, 188, 91);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.rgb(165, 166, 174);

    private LinearLayout mainLayout;
    private LinearLayout statisticsRow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BLACK);
        getWindow().setNavigationBarColor(BLACK);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BLACK);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(dp(18), dp(20), dp(18), dp(30));
        mainLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        scroll.addView(mainLayout);
        setContentView(scroll);

        createHeader();
        createWelcome();
        createStatistics();
        createQuickActions();
        createSectionTitle();
        createMenu();
        createFooter();
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (statisticsRow != null) {
            refreshStatistics();
        }
    }

    private GradientDrawable shape(
            int color, int radius, int borderColor) {

        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));

        if (borderColor != Color.TRANSPARENT) {
            d.setStroke(dp(1), borderColor);
        }

        return d;
    }

    private TextView text(
            String value, int size, int color) {

        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(
                Typeface.create("sans-serif", Typeface.BOLD)
        );
        t.setGravity(Gravity.CENTER);
        t.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        return t;
    }

    private void createHeader() {

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(15), dp(14), dp(15), dp(14));
        header.setBackground(
                shape(CARD, 22, Color.rgb(100, 78, 38))
        );

        TextView logo = text("CS", 27, GOLD);
        logo.setBackground(
                shape(BLACK, 17, GOLD)
        );
        logo.setPadding(dp(15), dp(12), dp(15), dp(12));

        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setGravity(Gravity.CENTER_VERTICAL);
        titles.setPadding(dp(14), 0, 0, 0);

        TextView name = text(
                "CHALAK STORE PRO", 19, GOLD
        );
        name.setGravity(Gravity.RIGHT);

        TextView subtitle = text(
                "سیستەمی کۆگا و فرۆشگا", 15, WHITE
        );
        subtitle.setGravity(Gravity.RIGHT);

        titles.addView(name);
        titles.addView(subtitle);

        header.addView(logo);
        header.addView(titles);

        mainLayout.addView(header);
    }

    private void createWelcome() {

        LinearLayout welcome = new LinearLayout(this);
        welcome.setOrientation(LinearLayout.VERTICAL);
        welcome.setPadding(dp(20), dp(23), dp(20), dp(23));
        welcome.setBackground(
                shape(CARD2, 23, Color.rgb(115, 88, 42))
        );

        TextView small = text(
                "بەخێربێیت", 15, GOLD
        );
        small.setGravity(Gravity.RIGHT);

        TextView title = text(
                "بەڕێوەبردنی فرۆشگاکەت", 23, WHITE
        );
        title.setGravity(Gravity.RIGHT);
        title.setPadding(0, dp(8), 0, dp(8));

        TextView description = text(
                "هەموو کارەکانی کۆگا لە یەک شوێن",
                14, GRAY
        );
        description.setGravity(Gravity.RIGHT);

        welcome.addView(small);
        welcome.addView(title);
        welcome.addView(description);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        -1, -2
                );
        p.setMargins(0, dp(22), 0, dp(18));

        mainLayout.addView(welcome, p);
    }

    private void createStatistics() {

        statisticsRow = new LinearLayout(this);
        statisticsRow.setOrientation(
                LinearLayout.HORIZONTAL
        );
        statisticsRow.setGravity(Gravity.CENTER);

        mainLayout.addView(statisticsRow);

        refreshStatistics();
    }

    private LinearLayout statCard(
            String number, String title, String symbol) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(dp(8), dp(15), dp(8), dp(15));

        card.setBackground(
                shape(CARD, 20, Color.rgb(83, 68, 43))
        );

        TextView icon = text(symbol, 23, GOLD);
        icon.setPadding(0, 0, 0, dp(5));

        TextView value = text(number, 28, WHITE);

        TextView label = text(title, 14, GRAY);
        label.setPadding(0, dp(5), 0, 0);

        card.addView(icon);
        card.addView(value);
        card.addView(label);

        return card;
    }

    private void refreshStatistics() {

        if (statisticsRow == null) return;

        statisticsRow.removeAllViews();

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(0, dp(125), 1);

        params.setMargins(dp(4), 0, dp(4), 0);

        statisticsRow.addView(
                statCard(
                        String.valueOf(
                                StoreData.getProductCount(this)
                        ),
                        "کۆی کاڵاکان",
                        "▦"
                ),
                new LinearLayout.LayoutParams(params)
        );

        statisticsRow.addView(
                statCard(
                        String.valueOf(
                                StoreData.getSalesCount(this)
                        ),
                        "کۆی فرۆشتن",
                        "↗"
                ),
                new LinearLayout.LayoutParams(params)
        );
    }

    private void createQuickActions() {

        TextView title = text(
                "خێرا دەست پێبکە", 19, GOLD
        );
        title.setGravity(Gravity.RIGHT);
        title.setPadding(0, dp(25), 0, dp(12));

        mainLayout.addView(title);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        row.addView(
                quickButton("＋", "فرۆشتنی نوێ"),
                new LinearLayout.LayoutParams(
                        0, dp(85), 1
                )
        );

        row.addView(
                quickButton("▦", "کاڵای نوێ"),
                new LinearLayout.LayoutParams(
                        0, dp(85), 1
                )
        );

        mainLayout.addView(row);
    }

    private LinearLayout quickButton(
            String symbol, String label) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setBackground(
                shape(CARD2, 18, Color.rgb(91, 72, 39))
        );

        TextView icon = text(symbol, 25, GOLD);
        TextView name = text(label, 14, WHITE);

        card.addView(icon);
        card.addView(name);

        card.setOnClickListener(v -> {

            if (label.equals("فرۆشتنی نوێ")) {
                startActivity(new Intent(
                        this, SalesActivity.class
                ));
            } else {
                startActivity(new Intent(
                        this, ProductsActivity.class
                ));
            }
        });

        LinearLayout.LayoutParams p =
                (LinearLayout.LayoutParams) card.getLayoutParams();

        return card;
    }

    private void createSectionTitle() {

        TextView title = text(
                "بەشەکانی سیستەم", 21, GOLD
        );

        title.setGravity(Gravity.RIGHT);
        title.setPadding(0, dp(28), 0, dp(13));

        mainLayout.addView(title);
    }

    private void createMenu() {

        addMenuCard(
                "فرۆشتن", "01",
                "تۆمارکردنی فرۆشتنی کاڵاکان"
        );

        addMenuCard(
                "کڕین", "02",
                "تۆمارکردنی کڕینی کاڵا"
        );

        addMenuCard(
                "کۆگا و بەرهەمەکان", "03",
                "بەڕێوەبردنی کاڵا و بڕی کۆگا"
        );

        addMenuCard(
                "کڕیاران", "04",
                "زانیاری و حسابی کڕیاران"
        );

        addMenuCard(
                "پارە و حسابات", "05",
                "بەڕێوەبردنی پارە و مامەڵەکان"
        );

        addMenuCard(
                "ڕاپۆرت و ئامار", "06",
                "بینینی داهات و خەرجی"
        );

        addMenuCard(
                "ڕێکخستن", "07",
                "ڕێکخستنی سیستەم"
        );
    }

    private void addMenuCard(
            String title, String number, String description) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(
                dp(15), dp(15), dp(15), dp(15)
        );

        card.setBackground(
                shape(CARD, 20, Color.rgb(64, 57, 42))
        );

        TextView icon = text(number, 17, GOLD);
        icon.setBackground(
                shape(BLACK, 14, Color.rgb(117, 88, 42))
        );

        icon.setPadding(
                dp(12), dp(13), dp(12), dp(13)
        );

        LinearLayout details = new LinearLayout(this);
        details.setOrientation(LinearLayout.VERTICAL);
        details.setGravity(Gravity.CENTER_VERTICAL);
        details.setPadding(dp(14), 0, 0, 0);

        TextView name = text(title, 18, WHITE);
        name.setGravity(Gravity.RIGHT);

        TextView desc = text(description, 13, GRAY);
        desc.setGravity(Gravity.RIGHT);
        desc.setPadding(0, dp(5), 0, 0);

        details.addView(name);
        details.addView(desc);

        TextView arrow = text("‹", 28, GOLD);

        card.addView(icon);
        card.addView(details,
                new LinearLayout.LayoutParams(
                        0, -2, 1
                ));
        card.addView(arrow);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, dp(5), 0, dp(7));

        mainLayout.addView(card, params);

        card.setElevation(dp(2));

        card.setOnClickListener(v -> openSection(title));
    }

    private void openSection(String title) {

        if (title.equals("فرۆشتن")) {

            startActivity(new Intent(
                    this, SalesActivity.class
            ));

        } else if (title.equals("کڕین")) {

            startActivity(new Intent(
                    this, PurchaseActivity.class
            ));

        } else if (title.equals("کۆگا و بەرهەمەکان")) {

            startActivity(new Intent(
                    this, ProductsActivity.class
            ));

        } else {

            new AlertDialog.Builder(this)
                    .setTitle(title)
                    .setMessage(
                            "ئەم بەشە لە قۆناغی داهاتوودا تەواو دەکرێت."
                    )
                    .setPositiveButton("باشە", null)
                    .show();
        }
    }

    private void createFooter() {

        View line = new View(this);
        line.setBackgroundColor(
                Color.rgb(105, 80, 39)
        );

        LinearLayout.LayoutParams lineParams =
                new LinearLayout.LayoutParams(
                        -1, dp(1)
                );

        lineParams.setMargins(0, dp(25), 0, dp(15));

        mainLayout.addView(line, lineParams);

        TextView footer = text(
                "CHALAK STORE PRO",
                13, GOLD
        );

        mainLayout.addView(footer);

        TextView version = text(
                "VERSION 1.0  •  LOCAL SYSTEM",
                11, GRAY
        );

        version.setPadding(0, dp(5), 0, 0);
        mainLayout.addView(version);
    }
}
