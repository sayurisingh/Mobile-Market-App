package com.example.mobilemarket;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.body);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<Product> products = new ArrayList<>();
        products.add(new Product("iPhone 13", "R12,000", "Phone", "2005/05/04","Ethan"));
        products.add(new Product("Samsung TV", "R7,500","Phone", "2005/05/04","Ethan"));
        products.add(new Product("Gaming Chair", "R2,300","Phone", "2005/05/04","Ethan"));
        products.add(new Product("Gaming Chair", "R2,300","Phone", "2005/05/04","Ethan"));
        products.add(new Product("Gaming Chair", "R2,300","Phone", "2005/05/04","Ethan"));
        products.add(new Product("Gaming Chair", "R2,300","Phone", "2005/05/04","Ethan"));
        products.add(new Product("Gaming Chair", "R2,300","Phone", "2005/05/04","Ethan"));
        products.add(new Product("Gaming Chair", "R2,300","Phone", "2005/05/04","Ethan"));
        products.add(new Product("Gaming Chair", "R2,300","Phone", "2005/05/04","Ethan"));

        ProductAdapter adapter = new ProductAdapter(products);
        recyclerView.setAdapter(adapter);
        ViewCompat. setNestedScrollingEnabled(recyclerView, false);

        ImageView img= (ImageView) findViewById(R.id.bodylogo);
        img.setImageResource(R.drawable.logo);

    }
}