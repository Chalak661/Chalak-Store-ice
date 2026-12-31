
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class SalesActivity extends Activity {

    private final int BLACK = Color.rgb(13, 14, 18);
    private final int CARD = Color.rgb(29, 30, 37);
    private final int GOLD = Color.rgb(225, 180, 75);
    private final int WHITE = Color.WHITE;

    private LinearLayout content;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BLACK);
        getWindow().setNavigationBarColor(BLACK);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BLACK);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(18, 20, 18, 25);
        content.setLayoutDirection(LinearLayout.LAYOUT_DIRECTION_RTL);

        scroll.addView(content);
        setContentView(scroll);

        addTitle();
        showProducts();
    }

    private TextView makeText(String value, int size, int color) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);
        text.setTypeface(Typeface.DEFAULT_BOLD);
        text.setGravity(Gravity.CENTER);
        return text;
    }

    private void addTitle() {
        TextView title = makeText("بەشی فرۆشتن", 25, GOLD);
        title.setPadding(10, 15, 10, 25);
        content.addView(title);
    }

    private void showProducts() {
        content.removeViews(1, content.getChildCount() - 1);

        JSONArray products = StoreData.getProducts(this);

        if (products.length() == 0) {
            TextView empty = makeText(
                    "هیچ بەرهەمێک لە کۆگادا نییە",
                    18, WHITE
            );
            empty.setPadding(10, 30, 10, 30);
            content.addView(empty);
            return;
        }

        for (int i = 0; i < products.length(); i++) {
            JSONObject product = products.optJSONObject(i);

            if (product == null) continue;

            String name = product.optString("name", "بەرهەم");
            String price = product.optString("price", "0");
            String quantity = product.optString("quantity", "0");

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(16, 16, 16, 16);
            card.setBackgroundColor(CARD);

            TextView details = makeText(
                    name + "\nنرخ: " + price +
                    "\nبڕی بەردەست: " + quantity,
                    17, WHITE
            );

            Button sell = new Button(this);
            sell.setText("فرۆشتنی ئەم بەرهەمە");
            sell.setTextColor(BLACK);
            sell.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(GOLD)
            );

            sell.setOnClickListener(v ->
                    openSaleDialog(name, price, quantity)
            );

            card.addView(details);
            card.addView(sell);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(-1, -2);
            params.setMargins(0, 8, 0, 8);

            content.addView(card, params);
        }
    }

    private void openSaleDialog(
            String name,
            String price,
            String stock
    ) {
        EditText amount = new EditText(this);
        amount.setHint("بڕی فرۆشتن");
        amount.setInputType(2);

        EditText customer = new EditText(this);
        customer.setHint("ناوی کڕیار");

        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(20, 10, 20, 10);
        form.addView(customer);
        form.addView(amount);

        new AlertDialog.Builder(this)
                .setTitle("فرۆشتنی " + name)
                .setView(form)
                .setNegativeButton("پاشگەزبوونەوە", null)
                .setPositiveButton("تۆمارکردن", (dialog, which) -> {
                    saveSale(name, price, stock,
                            amount.getText().toString(),
                            customer.getText().toString());
                })
                .show();
    }

    private void saveSale(
            String name,
            String priceText,
            String stockText,
            String amountText,
            String customer
    ) {
        try {
            int quantity = Integer.parseInt(amountText.trim());
            int stock = Integer.parseInt(stockText.trim());
            double price = Double.parseDouble(priceText.trim());

            if (quantity <= 0 || quantity > stock || price < 0) {
                Toast.makeText(this,
                        "بڕ یان نرخ هەڵەیە",
                        Toast.LENGTH_LONG).show();
                return;
            }

            JSONArray products = StoreData.getProducts(this);

            for (int i = 0; i < products.length(); i++) {
                JSONObject product = products.optJSONObject(i);

                if (product != null &&
                        name.equals(product.optString("name"))) {

                    int currentStock =
                            Integer.parseInt(
                                    product.optString("quantity", "0")
                            );

                    if (quantity > currentStock) {
                        Toast.makeText(this,
                                "بڕی کاڵا بەس نییە",
                                Toast.LENGTH_LONG).show();
                        return;
                    }

                    product.put("quantity",
                            String.valueOf(currentStock - quantity));

                    if (!StoreData.saveList(
                            this, "products", products)) {
                        throw new Exception("نەتوانرا کۆگا نوێ بکرێتەوە");
                    }

                    JSONObject sale = new JSONObject();
                    sale.put("name", name);
                    sale.put("quantity", quantity);
                    sale.put("price", price);
                    sale.put("total", price * quantity);
                    sale.put("customer", customer);
                    sale.put("date", StoreDate.now());

                    if (!StoreData.addSale(this, sale)) {
                        product.put("quantity", String.valueOf(currentStock));
                        StoreData.saveList(this, "products", products);
                        throw new Exception("فرۆشتن پاشەکەوت نەکرا");
                    }

                    Toast.makeText(this,
                            "فرۆشتن بە سەرکەوتوویی تۆمار کرا",
                            Toast.LENGTH_LONG).show();

                    showProducts();
                    return;
                }
            }

            Toast.makeText(this,
                    "بەرهەم نەدۆزرایەوە",
                    Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            Toast.makeText(this,
                    "هەڵە لە تۆمارکردنی فرۆشتن",
                    Toast.LENGTH_LONG).show();
        }
    }
}
