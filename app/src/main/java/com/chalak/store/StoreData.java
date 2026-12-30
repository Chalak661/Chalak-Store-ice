package com.chalak.store;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class StoreData {

    private static final String PREFS_NAME = "ChalakStorePro";
    private static final String PRODUCTS = "products";
    private static final String SALES = "sales";
    private static final String PURCHASES = "purchases";
    private static final String CUSTOMERS = "customers";
    private static final String EXPENSES = "expenses";

    private StoreData() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(
                PREFS_NAME,
                Context.MODE_PRIVATE
        );
    }

    public static JSONArray getList(Context context, String key) {
        String saved = prefs(context).getString(key, "[]");

        try {
            return new JSONArray(saved);
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    public static boolean saveList(
            Context context,
            String key,
            JSONArray data
    ) {
        return prefs(context).edit()
                .putString(key, data.toString())
                .commit();
    }

    public static boolean addItem(
            Context context,
            String key,
            JSONObject item
    ) {
        JSONArray data = getList(context, key);
        data.put(item);
        return saveList(context, key, data);
    }

    public static boolean removeItem(
            Context context,
            String key,
            int position
    ) {
        JSONArray data = getList(context, key);

        if (position < 0 || position >= data.length()) {
            return false;
        }

        JSONArray updated = new JSONArray();

        for (int i = 0; i < data.length(); i++) {
            if (i != position) {
                updated.put(data.opt(i));
            }
        }

        return saveList(context, key, updated);
    }

    public static boolean clearList(Context context, String key) {
        return saveList(context, key, new JSONArray());
    }

    public static JSONArray getProducts(Context context) {
        return getList(context, PRODUCTS);
    }

    public static JSONArray getSales(Context context) {
        return getList(context, SALES);
    }

    public static JSONArray getPurchases(Context context) {
        return getList(context, PURCHASES);
    }

    public static JSONArray getCustomers(Context context) {
        return getList(context, CUSTOMERS);
    }

    public static JSONArray getExpenses(Context context) {
        return getList(context, EXPENSES);
    }

    public static boolean addProduct(Context context, JSONObject product) {
        return addItem(context, PRODUCTS, product);
    }

    public static boolean addSale(Context context, JSONObject sale) {
        return addItem(context, SALES, sale);
    }

    public static boolean addPurchase(Context context, JSONObject purchase) {
        return addItem(context, PURCHASES, purchase);
    }

    public static boolean addCustomer(Context context, JSONObject customer) {
        return addItem(context, CUSTOMERS, customer);
    }

    public static boolean addExpense(Context context, JSONObject expense) {
        return addItem(context, EXPENSES, expense);
    }

    public static int getProductCount(Context context) {
        return getProducts(context).length();
    }

    public static int getSalesCount(Context context) {
        return getSales(context).length();
    }
}
