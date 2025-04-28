package com.example.mobilemarket;

import java.util.Date;

public class Product {
    private String name;
    private String price;
    private String description;
    private String date;
    private String user;

    public Product(String name, String price, String description, String date, String user) {
        this.name = name;
        this.user= user;
        this.price = price;
        this.description= description;
        this.date= date;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getDate(){return date;}
    public String getUser(){return user;}
}