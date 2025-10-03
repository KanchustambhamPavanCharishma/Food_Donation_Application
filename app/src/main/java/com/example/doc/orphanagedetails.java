package com.example.doc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import android.content.Intent;
import android.net.Uri;
import android.view.View;

public class orphanagedetails extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orphanagedetails);
    }

    public void onPhoneNumberClick(View view) {
        String phoneNumber = "+91 9908857545";
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    public void onLocationClick(View view) {
        String location = "Door No 8-22-17, Datlavari Street, Gandhi Nagar, Kakinada - 533004";
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    public void booknow(View view) {
        Intent i=new Intent(orphanagedetails.this,details.class);
        startActivity(i);
    }

    public void hello(View view) {
        Intent i=new Intent(orphanagedetails.this,home.class);
        startActivity(i);
    }
}