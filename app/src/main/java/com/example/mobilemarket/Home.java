package com.example.mobilemarket;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.body);

        userId = getIntent().getStringExtra("user_id");

        Button btnSell = findViewById(R.id.btnSell);
        btnSell.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, SellPage.class);
            intent.putExtra("user_id", userId);
            startActivityForResult(intent, 1);
        });

//        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        productList = new ArrayList<>();
        adapter = new ProductAdapter(productList);
        recyclerView.setAdapter(adapter);

        fetchProducts();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            productList.clear();
            fetchProducts();
        }
    }

    private void fetchProducts() {
        String url = "https://lamp.ms.wits.ac.za/home/s2859841/get_products.php";

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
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
                            progressBar.setVisibility(View.GONE);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(Home.this, "Error parsing products", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(Home.this, "Error fetching products: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);
                    }
                });

        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }
}
