package com.saifinuha.kopkita;

public class SavedOrder {
    private final String id;
    private final String customerName;
    private final String summaryText;
    private final long timestamp;

    public SavedOrder(String id, String customerName, String summaryText, long timestamp) {
        this.id = id;
        this.customerName = customerName;
        this.summaryText = summaryText;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String serialize() {
        return id + ":::" + customerName + ":::" + timestamp + ":::" + summaryText.replace("\n", "[NEWLINE]");
    }

    public static SavedOrder deserialize(String data) {
        if (data == null || data.trim().isEmpty()) return null;
        String[] parts = data.split(":::", 4);
        if (parts.length < 4) return null;
        try {
            String id = parts[0];
            String customerName = parts[1];
            long timestamp = Long.parseLong(parts[2]);
            String summaryText = parts[3].replace("[NEWLINE]", "\n");
            return new SavedOrder(id, customerName, summaryText, timestamp);
        } catch (Exception e) {
            return null;
        }
    }
}
