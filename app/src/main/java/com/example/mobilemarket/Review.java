package com.example.mobilemarket;

public class Review {
    private String username;
    private String date;
    private float rating;
    private String comment;

    public Review(float rating, String username, String date, String comment) {
        this.rating = rating;
        this.username = username;
        this.date = date;
        this.comment = comment;
    }

    public String getusername() { return username; }
    public String getdate() { return date; }
    public float getrating() { return rating; }
    public String getComment() { return comment; }
}
