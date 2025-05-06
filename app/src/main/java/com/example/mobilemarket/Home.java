package com.example.mobilemarket;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.body);

        // Initialize views
        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize data
        productList = new ArrayList<>();
        adapter = new ProductAdapter(productList);
        recyclerView.setAdapter(adapter);

        // Fetch products
        fetchProducts();
    }

    private void fetchProducts() {
        String url = "https://lamp.ms.wits.ac.za/home/s2859841/get_products.php";  // Update this with your server URL

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            // Parse the response JSON array
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject productObject = response.getJSONObject(i);
                                Product product = new Product(
                                        productObject.getString("Product_Id"),
                                        productObject.getString("Product_Name"),
                                        productObject.getString("Product_Price"),
                                        productObject.getString("Product_Description"),
                                        productObject.getString("Date_posted"),
                                        productObject.getString("User_Username"),
                                        (float) productObject.getDouble("Average_Rating")  // Parse average rating
                                );

                                // Add product to the list
                                productList.add(product);
                            }

                            // Notify adapter that the data has changed
                            adapter.notifyDataSetChanged();
                            progressBar.setVisibility(View.GONE);  // Hide progress bar after data is loaded

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(Home.this, "Error parsing products", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error
                        Toast.makeText(Home.this, "Error fetching products: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);  // Hide progress bar on error
                    }
                });

        // Add the request to the Volley request queue
        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }

}
