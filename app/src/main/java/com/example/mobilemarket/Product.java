package com.example.mobilemarket;

public class Product {
    private String productId;
    private String name;
    private String price;
    private String description;
    private String date;
    private String username;
    private float averageRating;

    public Product(String productId, String name, String price, String description, String date, String username, float averageRating) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.description = description;
        this.date = date;
        this.username = username;
        this.averageRating = averageRating;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public String getUsername() {
        return username;
    }

    public float getAverageRating() {
        return averageRating;
    }
}
