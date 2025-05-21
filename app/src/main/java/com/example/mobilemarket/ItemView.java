package com.example.mobilemarket;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ItemView extends AppCompatActivity {
    RecyclerView reviewRecyclerView;
    TextView nameView, sellerView, descriptionView, priceView, avgRatingView;
    RatingBar ratingBar;
    ReviewAdapter adapter;
    List<Review> reviews;
    private String productId;
    private String userId;

    private final ActivityResultLauncher<Intent> ratingActivityLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            fetchReviews(productId); // Refresh
                        }
                    }
            );


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.itemview);

        // Bind views
        nameView = findViewById(R.id.item_name);
        sellerView = findViewById(R.id.seller_name);
        descriptionView = findViewById(R.id.item_description);
        priceView = findViewById(R.id.item_price);
        avgRatingView = findViewById(R.id.average_rating);
        ratingBar = findViewById(R.id.rating_bar);
        reviewRecyclerView = findViewById(R.id.reviewRecyclerView);
        Button rateButton = findViewById(R.id.rate_button);

        // Setup RecyclerView
        reviews = new ArrayList<>();
        adapter = new ReviewAdapter(reviews);
        reviewRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        reviewRecyclerView.setAdapter(adapter);

        // Get data from Intent, including userId
        productId = getIntent().getStringExtra("product_id");
        userId = getIntent().getStringExtra("user_id");

        if (userId == null || productId == null) {
            Toast.makeText(this, "Cannot rate: missing user or product ID", Toast.LENGTH_SHORT).show();
            return;
        }

        String name = getIntent().getStringExtra("name");
        String seller = getIntent().getStringExtra("username");
        String description = getIntent().getStringExtra("description");
        String price = getIntent().getStringExtra("price");
        float rating = getIntent().getFloatExtra("rating", 0f);

        // Populate views
        nameView.setText(name);
        sellerView.setText("Seller: " + seller);
        descriptionView.setText(description);
        priceView.setText("R" + price);
        avgRatingView.setText("Average Rating: " + String.format("%.1f", rating));
        ratingBar.setRating(rating);

        // Fetch reviews for this product
        if (productId != null) {
            fetchReviews(productId);
        } else {
            Toast.makeText(this, "Product ID missing!", Toast.LENGTH_SHORT).show();
        }
        if (name == null || seller == null || description == null || price == null) {
            Toast.makeText(this, "Product data missing!", Toast.LENGTH_SHORT).show();
        }

        rateButton.setOnClickListener(v -> {
            // Debugging logs
            Log.d("ItemView", "Rate button clicked");

            if (userId == null || productId == null) {
                Log.d("ItemView", "Cannot rate: Missing user or product ID");
                Toast.makeText(this, "Cannot rate: missing user or product ID", Toast.LENGTH_SHORT).show();
                return;
            }
            nameView.setText(name);
            sellerView.setText("Seller: " + seller);
            descriptionView.setText(description);
            priceView.setText("R" + price);
            avgRatingView.setText("Average Rating: " + String.format("%.1f", rating));
            ratingBar.setRating(rating);

            Log.d("ItemView", "Launching RatingActivity with userId: " + userId + ", productId: " + productId);
            Intent intent = new Intent(ItemView.this, RatingActivity.class);
            intent.putExtra("product_id", productId);
            intent.putExtra("user_id", userId);
            ratingActivityLauncher.launch(intent);
        });

    }

    private void fetchReviews(String productId) {
        String url = "https://lamp.ms.wits.ac.za/home/s2859841/get_reviews.php?product_id=" + productId;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET, url, null,
                response -> {
                    reviews.clear();
                    try {
                        float average = (float) response.getDouble("average");
                        avgRatingView.setText("Average Rating: " + String.format("%.1f", average));
                        ratingBar.setRating(average);

                        JSONArray reviewArray = response.getJSONArray("reviews");
                        for (int i = 0; i < reviewArray.length(); i++) {
                            JSONObject obj = reviewArray.getJSONObject(i);
                            float rating = (float) obj.getDouble("rating");
                            String username = obj.getString("username");
                            String comment = obj.optString("comment", "");
                            String date = obj.optString("date", "");

                            reviews.add(new Review(rating, username, date, comment));
                        }

                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Parsing error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    error.printStackTrace();
                    Toast.makeText(this, "Failed to load reviews", Toast.LENGTH_SHORT).show();
                }
        );

        Volley.newRequestQueue(this).add(request);
    }



}
