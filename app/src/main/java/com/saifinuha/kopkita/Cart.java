package com.saifinuha.kopkita;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private static Cart instance;
    private final List<CartItem> items = new ArrayList<>();

    private Cart() {}

    public static Cart getInstance() {
        if (instance == null) instance = new Cart();
        return instance;
    }

    public void addItem(CartItem item) { items.add(item); }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) items.remove(index);
    }

    public List<CartItem> getItems()  { return items; }

    public int getTotalPrice() {
        int total = 0;
        for (CartItem item : items) total += item.getTotalPrice();
        return total;
    }

    public int  getItemCount() { return items.size(); }
    public void clear()        { items.clear(); }
}

