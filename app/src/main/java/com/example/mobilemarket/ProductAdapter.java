package com.example.mobilemarket;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;
    private Context context;
    private String userId;

    public ProductAdapter(Context context, List<Product> productList, String userId) {
        this.context = context;
        this.productList = productList;
        this.userId = userId;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_card, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductViewHolder holder, int position) {
        Product product = productList.get(position);

        holder.name.setText(product.getName());
        holder.username.setText("Seller: " + product.getUsername());
        holder.price.setText("R" + product.getPrice());
        holder.date.setText(product.getDate());
        holder.description.setText(product.getDescription());
        holder.ratingBar.setRating(product.getAverageRating());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ItemView.class);
            intent.putExtra("product_id", product.getProductId());
            intent.putExtra("name", product.getName());
            intent.putExtra("description", product.getDescription());
            intent.putExtra("price", product.getPrice());
            intent.putExtra("username", product.getUsername());
            intent.putExtra("rating", product.getAverageRating());
            intent.putExtra("user_id", userId);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView name, price, description, date, username;
        RatingBar ratingBar;

        public ProductViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.productName);
            price = itemView.findViewById(R.id.productPrice);
            description = itemView.findViewById(R.id.productDescription);
            date = itemView.findViewById(R.id.productDate);
            username = itemView.findViewById(R.id.productUsername);
            ratingBar = itemView.findViewById(R.id.ratingBar);
        }
    }
}
