package com.example.mobilemarket;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Home extends AppCompatActivity {

    private ProductAdapter adapter;
    private SearchView searchView;
    private List<Product> fullProductList = new ArrayList<>();

    private ProgressBar progressBar;
    private List<Product> productList;
    private RecyclerView recyclerView;
    private String userId;
    private RecyclerView searchResultsRecyclerView;
    private SearchResultAdapter searchAdapter;
    private List<Product> searchResults = new ArrayList<>();


    private final ActivityResultLauncher<Intent> sellLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            productList.clear();
                            fetchProducts();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.body);


        userId = getIntent().getStringExtra("user_id");
        if (userId == null) {
            Toast.makeText(this, "User ID is missing!", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Setup Sell Button
        Button btnSell = findViewById(R.id.btnSell);
        btnSell.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, SellPage.class);
            intent.putExtra("user_id", userId);
            sellLauncher.launch(intent);
        });

        // Setup RecyclerView
        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        searchResultsRecyclerView = findViewById(R.id.searchResultsRecyclerView);
        searchResultsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        searchAdapter = new SearchResultAdapter(this, searchResults, userId);

        searchResultsRecyclerView.setAdapter(searchAdapter);

        productList = new ArrayList<>();
        adapter = new ProductAdapter(this, productList, userId);
        recyclerView.setAdapter(adapter);

        fetchProducts();
        searchView = findViewById(R.id.searchView);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterProducts(newText);
                return true;
            }
        });
    }
    private void filterProducts(String query) {
        if (query.trim().isEmpty()) {
            searchResultsRecyclerView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            return;
        }

        searchResults.clear();
        for (Product product : fullProductList) {
            if (product.getName().toLowerCase().contains(query.toLowerCase())) {
                searchResults.add(product);
            }
        }
        searchAdapter.notifyDataSetChanged();
        recyclerView.setVisibility(View.GONE);
        searchResultsRecyclerView.setVisibility(View.VISIBLE);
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
                        productList.clear();
                        fullProductList.clear();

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

                            productList.add(0, product);
                            fullProductList.add(0, product);
                        }
                        adapter.notifyDataSetChanged();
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
