package com.saifinuha.kopkita;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OrderHistoryManager {

    private static final String PREF_NAME = "KopKitaOrderHistoryPref";
    private static final String KEY_ORDERS = "saved_orders_set";

    public static void saveOrder(Context context, SavedOrder order) {
        if (context == null || order == null) return;
        List<SavedOrder> list = getSavedOrders(context);
        list.add(0, order); // Pesanan terbaru di paling atas
        saveAllOrders(context, list);
    }

    public static List<SavedOrder> getSavedOrders(Context context) {
        List<SavedOrder> orders = new ArrayList<>();
        if (context == null) return orders;
        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Set<String> set = pref.getStringSet(KEY_ORDERS, new HashSet<>());
        for (String raw : set) {
            SavedOrder order = SavedOrder.deserialize(raw);
            if (order != null) {
                orders.add(order);
            }
        }
        // Urutkan berdasarkan timestamp descending (terbaru dulu)
        orders.sort((o1, o2) -> Long.compare(o2.getTimestamp(), o1.getTimestamp()));
        return orders;
    }

    public static void deleteOrder(Context context, String id) {
        if (context == null || id == null) return;
        List<SavedOrder> list = getSavedOrders(context);
        List<SavedOrder> newList = new ArrayList<>();
        for (SavedOrder order : list) {
            if (!order.getId().equals(id)) {
                newList.add(order);
            }
        }
        saveAllOrders(context, newList);
    }

    public static void clearAllOrders(Context context) {
        if (context == null) return;
        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        pref.edit().remove(KEY_ORDERS).apply();
    }

    private static void saveAllOrders(Context context, List<SavedOrder> list) {
        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>();
        for (SavedOrder order : list) {
            set.add(order.serialize());
        }
        pref.edit().putStringSet(KEY_ORDERS, set).apply();
    }
}
