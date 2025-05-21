package com.example.mobilemarket;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder> {

    private List<Review> reviewList;

    public ReviewAdapter(List<Review> reviewList) {
        this.reviewList = reviewList;
    }

    public static class ReviewViewHolder extends RecyclerView.ViewHolder {
        TextView textUsername, textReviewDate, textComment;
        RatingBar ratingBar;

        public ReviewViewHolder(View itemView) {
            super(itemView);
            ratingBar = itemView.findViewById(R.id.ratingBar);
            textUsername = itemView.findViewById(R.id.textUsername);
            textReviewDate = itemView.findViewById(R.id.textReviewDate);
            textComment = itemView.findViewById(R.id.textReviewComment);
        }
    }

    @NonNull
    @Override
    public ReviewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rating_card, parent, false);
        return new ReviewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReviewViewHolder holder, int position) {
        Review review = reviewList.get(position);
        holder.ratingBar.setRating(review.getrating());
        holder.textUsername.setText("Reviewed by: " + review.getusername());
        holder.textReviewDate.setText(review.getdate());
        holder.textComment.setText(review.getComment());
    }

    @Override
    public int getItemCount() {
        return reviewList.size();
    }
}
