package com.example.mobilemarket;

import java.util.Date;

public class Review {
    private String username;
    private String date;
    private float rating;
    public Review( float rating, String username, String date) {

        this.rating = rating;
        this.username = username;
        this.date = date;
    }
    public String getusername(){ return username;}
    public String getdate(){return date;}
    public float getrating(){return rating;}

}