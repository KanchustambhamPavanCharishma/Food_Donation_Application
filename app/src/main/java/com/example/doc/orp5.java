package com.example.doc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;

public class orp5 extends AppCompatActivity {
    Button donate;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orp5);
        donate= (Button) findViewById(R.id.btnBookNow);
        donate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(orp5.this,details.class);
                startActivity(i);
            }
        });
    }

    public void onPhoneNumberClick(View view) {
        String phoneNumber = "099510 84108";
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    public void onLocationClick(View view) {
        String location = "D. NO. 102, 1A, varalakshmi Nagar, SBI Coloney, Vakalapudi, Kakinada, Andhra Pradesh 533005";
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }


    public void hello(View view) {
        Intent intent=new Intent(orp5.this, home.class);
        startActivity(intent);
    }

}