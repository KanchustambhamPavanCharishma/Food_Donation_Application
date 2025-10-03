package com.example.doc;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
public class Profile extends AppCompatActivity {

    private TextView profileName, profileEmail;
    private ImageView profileImage;
    private Button editProfileButton, logoutButton;
    private FirebaseAuth fAuth;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize UI elements
        profileName = findViewById(R.id.profile_name);
        profileEmail = findViewById(R.id.profile_email);
        profileImage = findViewById(R.id.profile_image);
        logoutButton = findViewById(R.id.logoutbtn);
        fAuth = FirebaseAuth.getInstance();

        // Set user information
        if (fAuth.getCurrentUser() != null) {
            profileName.setText(fAuth.getCurrentUser().getDisplayName()); // Display name
            profileEmail.setText(fAuth.getCurrentUser().getEmail()); // Email
        }
    }

    public void alert(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder
                (Profile.this);

        builder.setTitle("Alert");
        builder.setMessage("Do you want to go to the Home Page?");
        builder.setIcon(R.drawable.alert);
        builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });
        builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    public void ratings(View view) {
        Intent intent = new Intent(Profile.this, Ratings.class);
        startActivity(intent);
    }
}