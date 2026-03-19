package com.example.javaweek10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {
    private List<Movie> movies;

    public MovieAdapter(List<Movie> movies) {
        this.movies = movies;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // This inflates the individual row layout we will create next
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.bind(movie);
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleText, yearText, genreText;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.titleTextView);
            yearText = itemView.findViewById(R.id.yearTextView);
            genreText = itemView.findViewById(R.id.genreTextView);
        }

        public void bind(Movie movie) {
            titleText.setText(movie.getTitle());
            // Handling the Integer year safely
            yearText.setText("Year: " + (movie.getYear() <= 0 ? "N/A" : movie.getYear()));
            genreText.setText("Genre: " + movie.getGenre());
        }
    }
}