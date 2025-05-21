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


        Button backButton = findViewById(R.id.back2);
        backButton.setOnClickListener(view -> finish());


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


        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Posting product...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {

                    progressDialog.dismiss();


                    Toast.makeText(SellPage.this, "Product posted successfully!", Toast.LENGTH_LONG).show();


                    Intent resultIntent = new Intent();
                    setResult(RESULT_OK, resultIntent);
                    finish();
                },
                error -> {

                    progressDialog.dismiss();


                    Toast.makeText(SellPage.this, "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                }) {
            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();
                params.put("user_id", userId);
                params.put("name", name);
                params.put("price", price);
                params.put("description", description);
                return params;
            }
        };


        Volley.newRequestQueue(this).add(request);
    }
}
