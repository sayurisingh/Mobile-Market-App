package com.example.mobilemarket;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Home extends AppCompatActivity {

    private ProductAdapter adapter;
    private ProgressBar progressBar;
    private List<Product> productList;
    private RecyclerView recyclerView;
    private String userId;


    private final ActivityResultLauncher<Intent> sellLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            productList.clear();
                            fetchProducts(); // ✅ Refresh the product list
                        }
                    });


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.body);

        // ✅ Get user_id passed from login
        userId = getIntent().getStringExtra("user_id");

        // ✅ Show confirmation Toast (for debugging)
        //Toast.makeText(this, "Home received user_id = " + userId, Toast.LENGTH_SHORT).show();

        // ✅ Set up "Sell My Item" button
        Button btnSell = findViewById(R.id.btnSell);
        btnSell.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, SellPage.class);
            intent.putExtra("user_id", userId);
            sellLauncher.launch(intent);
        });

        // ✅ Set up RecyclerView and Adapter
        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        productList = new ArrayList<>();
        adapter = new ProductAdapter(productList);
        recyclerView.setAdapter(adapter);

        // ✅ Fetch product data from server
        fetchProducts();
    }

    private void fetchProducts() {
        String url = "https://lamp.ms.wits.ac.za/home/s2859841/get_products.php";

        progressBar.setVisibility(View.VISIBLE);

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        productList.clear();
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject productObject = response.getJSONObject(i);

                            Product product = new Product(
                                    productObject.getString("Product_ID"),
                                    productObject.getString("Product_Name"),
                                    productObject.getString("Product_Price"),
                                    productObject.getString("Product_Description"),
                                    productObject.getString("Date_posted"),
                                    productObject.getString("User_Username"),
                                    (float) productObject.getDouble("Average_Rating")
                            );
                            productList.add(product);
                        }
                        adapter.notifyDataSetChanged();
                        //Toast.makeText(Home.this, "Loaded " + productList.size() + " items", Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        Toast.makeText(Home.this, "Error parsing products", Toast.LENGTH_SHORT).show();
                        e.printStackTrace();
                    } finally {
                        progressBar.setVisibility(View.GONE);
                    }
                },
                error -> {
                    Toast.makeText(Home.this, "Error fetching products: " + error.getMessage(), Toast.LENGTH_LONG).show();
                    progressBar.setVisibility(View.GONE);
                }
        );

        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }
}
