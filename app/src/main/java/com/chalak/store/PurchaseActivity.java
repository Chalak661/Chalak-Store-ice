package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class PurchaseActivity extends Activity {

    private final int BLACK = Color.rgb(13, 14, 18);
    private final int CARD = Color.rgb(29, 30, 37);
    private final int GOLD = Color.rgb(225, 180, 75);
    private final int WHITE = Color.WHITE;

    private LinearLayout mainLayout;
    private TextView totalProducts;
    private TextView totalPurchases;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BLACK);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(18, 24, 18, 24);
        mainLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        scroll.addView(mainLayout);
        setContentView(scroll);

        createHeader();
        createStatistics();
        createButtons();
        refreshStatistics();
    }

    private void createHeader() {
        TextView title = new TextView(this);
        title.setText("بەشی کڕین");
        title.setTextColor(GOLD);
        title.setTextSize(27);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 15, 10, 10);

        mainLayout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("زیادکردنی کاڵا و تۆمارکردنی کڕین");
        subtitle.setTextColor(WHITE);
        subtitle.setTextSize(15);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(5, 5, 5, 22);

        mainLayout.addView(subtitle);
    }

    private void createStatistics() {
        totalProducts = new TextView(this);
        totalPurchases = new TextView(this);

        addStatCard(totalProducts);
        addStatCard(totalPurchases);
    }

    private void addStatCard(TextView text) {
        text.setTextColor(GOLD);
        text.setTextSize(18);
        text.setTypeface(null, Typeface.BOLD);
        text.setGravity(Gravity.CENTER);
        text.setPadding(15, 20, 15, 20);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 7, 0, 7);

        text.setBackgroundColor(CARD);
        mainLayout.addView(text, params);
    }

    private void createButtons() {
        Button addPurchase = createButton("＋ تۆمارکردنی کڕینی نوێ");
        addPurchase.setOnClickListener(v -> showPurchaseDialog());

        Button back = createButton("گەڕانەوە");
        back.setOnClickListener(v -> finish());

        mainLayout.addView(addPurchase);
        mainLayout.addView(back);
    }

    private Button createButton(String title) {
        Button button = new Button(this);
        button.setText(title);
        button.setTextColor(BLACK);
        button.setTextSize(17);
        button.setTypeface(null, Typeface.BOLD);
        button.setAllCaps(false);
        button.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(GOLD)
        );

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 12, 0, 5);
        button.setLayoutParams(params);

        return button;
    }

    private EditText createInput(String hint, int inputType) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setTextColor(WHITE);
        input.setHintTextColor(Color.LTGRAY);
        input.setTextSize(16);
        input.setSingleLine(true);
        input.setInputType(inputType);
        input.setPadding(15, 12, 15, 12);
        input.setBackgroundColor(CARD);
        return input;
    }

    private void showPurchaseDialog() {

        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(20, 10, 20, 10);
        form.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        form.setBackgroundColor(BLACK);

        EditText name = createInput(
                "ناوی کاڵا",
                android.text.InputType.TYPE_CLASS_TEXT
        );

        EditText quantity = createInput(
                "بڕی کاڵا",
                android.text.InputType.TYPE_CLASS_NUMBER
        );

        EditText purchasePrice = createInput(
                "نرخی کڕین",
                android.text.InputType.TYPE_CLASS_NUMBER |
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        );

        EditText salePrice = createInput(
                "نرخی فرۆشتن",
                android.text.InputType.TYPE_CLASS_NUMBER |
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        );

        addFormField(form, name);
        addFormField(form, quantity);
        addFormField(form, purchasePrice);
        addFormField(form, salePrice);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("تۆمارکردنی کڕینی نوێ")
                .setView(form)
                .setPositiveButton("پاشەکەوت", null)
                .setNegativeButton("پاشگەزبوونەوە", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setTextColor(GOLD);

            dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                    .setTextColor(GOLD);

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {

                        String productName = name.getText().toString().trim();
                        String qtyText = quantity.getText().toString().trim();
                        String buyText = purchasePrice.getText().toString().trim();
                        String sellText = salePrice.getText().toString().trim();

                        if (productName.isEmpty() ||
                                qtyText.isEmpty() ||
                                buyText.isEmpty() ||
                                sellText.isEmpty()) {

                            Toast.makeText(this,
                                    "تکایە هەموو خانەکان پڕ بکەرەوە",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }

                        try {
                            int qty = Integer.parseInt(qtyText);
                            double buy = Double.parseDouble(buyText);
                            double sell = Double.parseDouble(sellText);

                            if (qty <= 0 || buy < 0 || sell < 0) {
                                Toast.makeText(this,
                                        "زانیارییەکان دروست بنووسە",
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }

                            savePurchase(productName, qty, buy, sell);
                            dialog.dismiss();

                        } catch (NumberFormatException e) {
                            Toast.makeText(this,
                                    "ژمارەکان بە دروستی بنووسە",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
        });

        dialog.show();
    }

    private void addFormField(LinearLayout form, EditText input) {
        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 7, 0, 7);
        form.addView(input, params);
    }

    private void savePurchase(
            String name,
            int quantity,
            double purchasePrice,
            double salePrice
    ) {

        try {
            JSONArray products = StoreData.getProducts(this);

            boolean found = false;

            for (int i = 0; i < products.length(); i++) {
                JSONObject product = products.getJSONObject(i);

                String oldName = product.optString("name", "");

                if (oldName.equalsIgnoreCase(name)) {
                    int oldQuantity = product.optInt("quantity", 0);

                    product.put("quantity", oldQuantity + quantity);
                    product.put("price", salePrice);

                    found = true;
                    break;
                }
            }

            if (!found) {
                JSONObject product = new JSONObject();

                product.put("name", name);
                product.put("quantity", quantity);
                product.put("price", salePrice);

                products.put(product);
            }

            StoreData.saveList(this, "products", products);

            JSONObject purchase = new JSONObject();

            purchase.put("name", name);
            purchase.put("quantity", quantity);
            purchase.put("purchasePrice", purchasePrice);
            purchase.put("price", purchasePrice);
            purchase.put("salePrice", salePrice);
            purchase.put("total", quantity * purchasePrice);
            purchase.put("date", StoreDate.now());

            StoreData.addPurchase(this, purchase);

            Toast.makeText(this,
                    "کڕین بە سەرکەوتوویی پاشەکەوت کرا",
                    Toast.LENGTH_LONG).show();

            refreshStatistics();

        } catch (Exception e) {
            Toast.makeText(this,
                    "هەڵەیەک ڕوویدا لە پاشەکەوتکردن",
                    Toast.LENGTH_LONG).show();
        }
    }

    private void refreshStatistics() {
        JSONArray products = StoreData.getProducts(this);
        JSONArray purchases = StoreData.getPurchases(this);

        totalProducts.setText(
                "کۆی جۆری کاڵاکان: " + products.length()
        );

        totalPurchases.setText(
                "کۆی تۆمارەکانی کڕین: " + purchases.length()
        );
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (totalProducts != null) {
            refreshStatistics();
        }
    }
}
