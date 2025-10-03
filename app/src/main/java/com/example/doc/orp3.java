package com.example.doc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;

public class orp3 extends AppCompatActivity {
    Button donate;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orp3);
        donate= (Button) findViewById(R.id.btnBookNow);
        donate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(orp3.this,details.class);
                startActivity(i);
            }
        });
    }

    public void onPhoneNumberClick(View view) {
        String phoneNumber = "081215 34453";
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    public void onLocationClick(View view) {
        String location = "2-43-29, Bhaskar Nagar Road, Bhaskar Nagar, Kakinada, Andhra Pradesh 533003";
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }


    public void hello(View view) {
        Intent intent=new Intent(orp3.this, home.class);
        startActivity(intent);
    }

}