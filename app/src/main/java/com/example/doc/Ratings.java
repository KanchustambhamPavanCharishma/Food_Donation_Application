package com.example.doc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Ratings extends AppCompatActivity {

    private RatingBar ratingBar;
    private Button submitRating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ratings);

        ratingBar = findViewById(R.id.ratingBar);
        submitRating = findViewById(R.id.submit_rating);

        submitRating.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                float rating = ratingBar.getRating();
                // Handle rating submission, e.g., save to a database or send to a server
                Toast.makeText(Ratings.this, "Rating submitted: " + rating, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
