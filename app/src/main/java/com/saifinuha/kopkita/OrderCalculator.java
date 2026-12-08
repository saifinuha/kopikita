package com.saifinuha.kopkita;

public class OrderCalculator {

    public int calculateTotal(int basePrice, int sizeExtra, boolean hasEspresso, boolean hasBoba) {
        int total = basePrice + sizeExtra;
        if (hasEspresso) total += 5000;
        if (hasBoba) total += 4000;
        return total;
    }
}

