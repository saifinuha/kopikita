package com.saifinuha.kopkita;

public class Product {
    private String name;
    private String description;
    private int basePrice;

    public Product(String name, String description, int basePrice) {
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getBasePrice() { return basePrice; }
}

