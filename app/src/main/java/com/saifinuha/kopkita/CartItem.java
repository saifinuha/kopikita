package com.saifinuha.kopkita;

import java.util.ArrayList;
import java.util.List;

public class CartItem {
    private final String productName;
    private final String sizeLabel;
    private final int    sizeExtra;
    private final boolean hasEspresso;
    private final boolean hasBoba;
    private final int    basePrice;

    public CartItem(String productName, String sizeLabel, int sizeExtra,
                    boolean hasEspresso, boolean hasBoba, int basePrice) {
        this.productName = productName;
        this.sizeLabel   = sizeLabel;
        this.sizeExtra   = sizeExtra;
        this.hasEspresso = hasEspresso;
        this.hasBoba     = hasBoba;
        this.basePrice   = basePrice;
    }

    public String  getProductName() { return productName; }
    public String  getSizeLabel()   { return sizeLabel; }

    public int getTotalPrice() {
        int total = basePrice + sizeExtra;
        if (hasEspresso) total += 5000;
        if (hasBoba)     total += 4000;
        return total;
    }

    public String getToppingsDescription() {
        List<String> toppings = new ArrayList<>();
        if (hasEspresso) toppings.add("Extra Espresso");
        if (hasBoba)     toppings.add("Boba Cream");
        if (toppings.isEmpty()) return "Tanpa topping";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < toppings.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(toppings.get(i));
        }
        return sb.toString();
    }
}

