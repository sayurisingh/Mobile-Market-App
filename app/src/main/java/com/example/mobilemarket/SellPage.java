package com.example.mobilemarket;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class SellPage extends AppCompatActivity {

    EditText edtName, edtPrice, edtDescription;
    Button btnSubmit;
    String userId;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sellpage);

        edtName = findViewById(R.id.edtName);
        edtPrice = findViewById(R.id.edtPrice);
        edtDescription = findViewById(R.id.edtDescription);
        btnSubmit = findViewById(R.id.btnSell);

        userId = getIntent().getStringExtra("user_id");

        // Debugging message
        //Toast.makeText(this, "SellPage got user_id = " + userId, Toast.LENGTH_LONG).show();

        // Back button click listener
        Button backButton = findViewById(R.id.back2);
        backButton.setOnClickListener(view -> finish());

        // Submit button click listener
        btnSubmit.setOnClickListener(view -> {
            String name = edtName.getText().toString().trim();
            String price = edtPrice.getText().toString().trim();
            String description = edtDescription.getText().toString().trim();

            if (name.isEmpty() || price.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                submitProduct(name, price, description);
            }
        });
    }

    private void submitProduct(String name, String price, String description) {
        String url = "https://lamp.ms.wits.ac.za/home/s2859841/sell_product.php";

        // Initialize ProgressDialog
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Posting product...");
        progressDialog.setCancelable(false); // Prevent dismissal by the user
        progressDialog.show(); // Show progress bar

        // Create the POST request to submit the product
        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    // Dismiss the progress dialog when response is received
                    progressDialog.dismiss();

                    // Show success message
                    Toast.makeText(SellPage.this, "Product posted successfully!", Toast.LENGTH_LONG).show();

                    // Return result to Home to refresh the list of products
                    Intent resultIntent = new Intent();
                    setResult(RESULT_OK, resultIntent);
                    finish(); // Close the SellPage and return to Home
                },
                error -> {
                    // Dismiss the progress dialog on error
                    progressDialog.dismiss();

                    // Show error message
                    Toast.makeText(SellPage.this, "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                // Add parameters for the request
                Map<String, String> params = new HashMap<>();
                params.put("user_id", userId);
                params.put("name", name);
                params.put("price", price);
                params.put("description", description);
                return params;
            }
        };

        // Add request to Volley request queue
        Volley.newRequestQueue(this).add(request);
    }
}
