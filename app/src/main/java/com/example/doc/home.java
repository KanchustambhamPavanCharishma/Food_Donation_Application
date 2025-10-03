package com.example.doc;

import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Bundle;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

public class home extends AppCompatActivity {
    ImageView myImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        myImageView = findViewById(R.id.myImageView);
        myImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, Profile.class);
                startActivity(intent);
            }
        });
    }
    public void onSearchIconClick(View view) {
        Intent intent=new Intent(home.this,orphandetails.class);
        startActivity(intent);
    }


    public void onSearchIconClick2(View view) {
        Intent intent=new Intent(home.this,orphanagedetails.class);
        startActivity(intent);

    }

    public void onSearchIconClick3(View view) {
        Intent intent=new Intent(home.this,orp3.class);
        startActivity(intent);
    }

    public void onSearchIconClick4(View view) {
        Intent intent=new Intent(home.this,orp4.class);
        startActivity(intent);
    }

    public void onSearchIconClick5(View view) {
        Intent intent=new Intent(home.this,orp5.class);
        startActivity(intent);
    }

    public void onSearchIconClick6(View view) {
        Intent intent=new Intent(home.this,orp6.class);
        startActivity(intent);
    }

    public void maps(View view) {
        Uri u=Uri.parse("https://www.google.com/maps/@16.9669273,82.2444032,15z?entry=ttu&g_ep=EgoyMDI0MDgyMS4wIKXMDSoASAFQAw%3D%3D");
        Intent i=new Intent(Intent.ACTION_VIEW,u);
        startActivity(i);
    }

    public void img(View view) {
        Intent u=new Intent(home.this, Profile.class);
        startActivity(u);
    }
}