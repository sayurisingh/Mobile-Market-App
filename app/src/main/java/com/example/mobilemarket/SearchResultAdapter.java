package com.example.mobilemarket;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SearchResultAdapter extends RecyclerView.Adapter<SearchResultAdapter.SearchViewHolder> {
    private final Context context;
    private final List<Product> searchResults;
    private final String userId;

    public SearchResultAdapter(Context context, List<Product> searchResults, String userId) {
        this.context = context;
        this.searchResults = searchResults;
        this.userId = userId;

    }




    @NonNull
    @Override
    public SearchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_search_result, parent, false);
        return new SearchViewHolder(view);
    }

    @Override

    public void onBindViewHolder(@NonNull SearchViewHolder holder, int position) {
        Product product = searchResults.get(position);
        holder.nameTextView.setText(product.getName());
        holder.priceTextView.setText("Price: R" + product.getPrice());

        // Add a click listener to open ItemView
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ItemView.class);
            intent.putExtra("product_id", product.getProductId());
            intent.putExtra("user_id", userId); // 👈 ADD THIS
            intent.putExtra("name", product.getName());
            intent.putExtra("username", product.getUsername());
            intent.putExtra("description", product.getDescription());
            intent.putExtra("price", product.getPrice());
            intent.putExtra("rating", product.getAverageRating());
            context.startActivity(intent);

        });
    }


    @Override
    public int getItemCount() {
        return searchResults.size();
    }

    static class SearchViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView, priceTextView;

        public SearchViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.searchItemName);
            priceTextView = itemView.findViewById(R.id.searchItemPrice);
        }
    }
}
