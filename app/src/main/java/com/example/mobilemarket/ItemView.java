package com.example.mobilemarket;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class ItemView extends AppCompatActivity {
    RecyclerView reviewRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.itemview); // your layout with the RecyclerView

        reviewRecyclerView = findViewById(R.id.reviewRecyclerView);
        reviewRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Review> reviews = Arrays.asList(
                new Review( 4.5f, "audiophile23", "2025-05-14"),
                new Review( 3.5f, "traveler88", "2025-05-12"),
                new Review( 5.0f, "fitguru", "2025-05-10")
                //add reviews here
        );

        ReviewAdapter adapter = new ReviewAdapter(reviews);
        reviewRecyclerView.setAdapter(adapter);
    }
}

