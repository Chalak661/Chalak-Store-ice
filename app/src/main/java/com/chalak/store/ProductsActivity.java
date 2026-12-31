
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class ProductsActivity extends Activity {

    private LinearLayout listLayout;
    private JSONArray products;

    private final int BACKGROUND = Color.rgb(13, 14, 18);
    private final int CARD = Color.rgb(29, 30, 37);
    private final int GOLD = Color.rgb(225, 180, 75);
    private final int WHITE = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        products = StoreData.getProducts(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 20, 18, 18);
        root.setBackgroundColor(BACKGROUND);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView title = new TextView(this);
        title.setText("بەشی کاڵاکان");
        title.setTextColor(GOLD);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView addButton = makeButton("+ زیادکردنی کاڵای نوێ");
        addButton.setOnClickListener(v -> showAddDialog());
        root.addView(addButton);

        ScrollView scroll = new ScrollView(this);
        listLayout = new LinearLayout(this);
        listLayout.setOrientation(LinearLayout.VERTICAL);
        listLayout.setPadding(0, 12, 0, 12);

        scroll.addView(listLayout);
        root.addView(scroll, new LinearLayout.LayoutParams(
                -1, 0, 1
        ));

        TextView back = makeButton("گەڕانەوە");
        back.setOnClickListener(v -> finish());
        root.addView(back);

        setContentView(root);
        refreshProducts();
    }

    private TextView makeButton(String text) {
        TextView button = new TextView(this);
        button.setText(text);
        button.setTextColor(WHITE);
        button.setTextSize(18);
        button.setTypeface(null, Typeface.BOLD);
        button.setGravity(Gravity.CENTER);
        button.setPadding(12, 16, 12, 16);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(CARD);
        bg.setCornerRadius(22);
        bg.setStroke(2, GOLD);
        button.setBackground(bg);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 12, 0, 6);
        button.setLayoutParams(params);

        return button;
    }

    private void refreshProducts() {
        products = StoreData.getProducts(this);
        listLayout.removeAllViews();

        if (products.length() == 0) {
            TextView empty = new TextView(this);
            empty.setText("هیچ کاڵایەک تۆمار نەکراوە");
            empty.setTextColor(WHITE);
            empty.setTextSize(18);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(10, 30, 10, 30);
            listLayout.addView(empty);
            return;
        }

        for (int i = 0; i < products.length(); i++) {
            JSONObject product = products.optJSONObject(i);
            if (product == null) continue;

            String name = product.optString("name", "بێ ناو");
            double price = product.optDouble("price", 0);
            int quantity = product.optInt("quantity", 0);

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(16, 14, 16, 14);
            card.setBackgroundColor(CARD);
            card.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

            GradientDrawable cardBg = new GradientDrawable();
            cardBg.setColor(CARD);
            cardBg.setCornerRadius(20);
            cardBg.setStroke(1, GOLD);
            card.setBackground(cardBg);

            TextView nameText = new TextView(this);
            nameText.setText("📦 " + name);
            nameText.setTextColor(GOLD);
            nameText.setTextSize(21);
            nameText.setTypeface(null, Typeface.BOLD);
            card.addView(nameText);

            TextView details = new TextView(this);
            details.setText(
                    "نرخی فرۆشتن: " + price +
                    "\nبڕی کاڵا: " + quantity
            );
            details.setTextColor(WHITE);
            details.setTextSize(17);
            details.setPadding(0, 8, 0, 8);
            card.addView(details);

            final int index = i;

            TextView delete = new TextView(this);
            delete.setText("سڕینەوەی کاڵا");
            delete.setTextColor(Color.rgb(255, 110, 110));
            delete.setTextSize(16);
            delete.setPadding(0, 8, 0, 4);
            delete.setOnClickListener(v -> confirmDelete(index));
            card.addView(delete);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(-1, -2);
            params.setMargins(0, 8, 0, 8);
            listLayout.addView(card, params);
        }
    }

    private void showAddDialog() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 10, 20, 10);

        EditText name = new EditText(this);
        name.setHint("ناوی کاڵا");
        name.setTextColor(Color.BLACK);
        name.setHintTextColor(Color.GRAY);
        layout.addView(name);

        EditText quantity = new EditText(this);
        quantity.setHint("بڕی کاڵا");
        quantity.setInputType(2);
        quantity.setTextColor(Color.BLACK);
        quantity.setHintTextColor(Color.GRAY);
        layout.addView(quantity);

        EditText price = new EditText(this);
        price.setHint("نرخی فرۆشتن");
        price.setInputType(8194);
        price.setTextColor(Color.BLACK);
        price.setHintTextColor(Color.GRAY);
        layout.addView(price);

        new AlertDialog.Builder(this)
                .setTitle("زیادکردنی کاڵای نوێ")
                .setView(layout)
                .setPositiveButton("زیادکردن", (dialog, which) -> {
                    String productName = name.getText().toString().trim();
                    String q = quantity.getText().toString().trim();
                    String p = price.getText().toString().trim();

                    if (productName.isEmpty() || q.isEmpty() || p.isEmpty()) {
                        Toast.makeText(this,
                                "هەموو خانەکان پڕ بکەرەوە",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    try {
                        int count = Integer.parseInt(q);
                        double amount = Double.parseDouble(p);

                        if (count <= 0 || amount < 0) {
                            Toast.makeText(this,
                                    "بڕ و نرخ دروست بنووسە",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }

                        for (int i = 0; i < products.length(); i++) {
                            JSONObject old = products.optJSONObject(i);
                            if (old != null &&
                                    old.optString("name").equalsIgnoreCase(productName)) {
                                Toast.makeText(this,
                                        "ئەم کاڵایە پێشتر هەیە",
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }
                        }

                        JSONObject item = new JSONObject();
                        item.put("name", productName);
                        item.put("quantity", count);
                        item.put("price", amount);

                        products.put(item);
                        StoreData.saveList(this, "products", products);

                        refreshProducts();

                        Toast.makeText(this,
                                "کاڵاکە زیاد کرا",
                                Toast.LENGTH_SHORT).show();

                    } catch (Exception e) {
                        Toast.makeText(this,
                                "زانیارییەکان دروست نین",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("پاشگەزبوونەوە", null)
                .show();
    }

    private void confirmDelete(int index) {
        new AlertDialog.Builder(this)
                .setTitle("سڕینەوەی کاڵا")
                .setMessage("دڵنیایت لە سڕینەوەی ئەم کاڵایە؟")
                .setPositiveButton("بەڵێ، بیسڕەوە", (dialog, which) -> {
                    products = StoreData.getProducts(this);
                    products.remove(index);
                    StoreData.saveList(this, "products", products);
                    refreshProducts();

                    Toast.makeText(this,
                            "کاڵاکە سڕایەوە",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("نەخێر", null)
                .show();
    }
}
