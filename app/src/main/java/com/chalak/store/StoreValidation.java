package com.chalak.store;

public final class StoreValidation {

    private StoreValidation() {
    }

    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidName(String name) {
        return !isEmpty(name) && name.trim().length() >= 2;
    }

    public static boolean isValidPrice(String price) {
        if (isEmpty(price)) {
            return false;
        }

        try {
            double value = Double.parseDouble(price.trim());
            return value > 0 && !Double.isInfinite(value)
                    && !Double.isNaN(value);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidQuantity(String quantity) {
        if (isEmpty(quantity)) {
            return false;
        }

        try {
            int value = Integer.parseInt(quantity.trim());
            return value >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidPhone(String phone) {
        if (isEmpty(phone)) {
            return false;
        }

        String cleaned = phone.replaceAll("[\\s+\\-()]", "");

        return cleaned.matches("[0-9]{7,15}");
    }

    public static boolean isValidAmount(double amount) {
        return amount >= 0
                && !Double.isNaN(amount)
                && !Double.isInfinite(amount);
    }
}
