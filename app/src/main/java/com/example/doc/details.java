package com.example.doc;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

public class details extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);
    }

    public void submit1(View view) {
        Intent intent=new Intent(details.this,userdetails.class);
        startActivity(intent);
    }

    public void donatefund(View view) {
        Intent intent=new Intent(details.this,payment.class);
        startActivity(intent);
    }
}