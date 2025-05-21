package com.example.mobilemarket;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class RatingActivity extends AppCompatActivity {

    RatingBar ratingBar;
    EditText edtDescriptionRating;
    Button submitButton;

    String productId, userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rating);
        Log.d("RatingActivity", "Activity started");

        ratingBar = findViewById(R.id.rating);
        edtDescriptionRating = findViewById(R.id.edtDescriptionRating);
        submitButton = findViewById(R.id.submit_rating);

        ratingBar.setStepSize(1.0f);
        ratingBar.setIsIndicator(false);

        productId = getIntent().getStringExtra("product_id");
        userId = getIntent().getStringExtra("user_id");

        if (userId == null || productId == null) {
            Toast.makeText(this, "Missing user or product ID", Toast.LENGTH_LONG).show();
            submitButton.setEnabled(false);
            return;
        }

        submitButton.setOnClickListener(v -> submitRating());
    }

    private void submitRating() {
        final int rating = Math.round(ratingBar.getRating());
        final String comment = edtDescriptionRating.getText().toString().trim();

        if (rating < 1 || rating > 5) {
            Toast.makeText(this, "Please select a rating between 1 and 5", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "https://lamp.ms.wits.ac.za/home/s2859841/rate_product.php";

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    Log.d("RatingResponse", "Server response: " + response);
                    if (response.toLowerCase().contains("success")) {
                        Toast.makeText(this, "Rating submitted!", Toast.LENGTH_SHORT).show();
                        setResult(RESULT_OK);
                        finish();
                    } else {
                        Toast.makeText(this, "Server error: " + response, Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    error.printStackTrace();
                    Toast.makeText(this, "Error submitting rating", Toast.LENGTH_SHORT).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("user_id", userId);
                params.put("product_id", productId);
                params.put("rating", String.valueOf(rating));
                params.put("comment", comment);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}
