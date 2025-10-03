package com.example.doc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.net.URI;

public class payment extends AppCompatActivity {


    private EditText upiId, amount;
    private Button payButton;
    private ImageView topImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate (savedInstanceState);
        setContentView (R.layout.activity_payment);

        upiId = findViewById (R.id.upi_id);
        amount = findViewById (R.id.amount);
        payButton = findViewById (R.id.pay_button);
        topImage = findViewById (R.id.top_image);
    }

    public void pay(View view) {

            Uri u = Uri.parse ("https://play.google.com/store/apps/details?id=com.phonepe.app");
            Intent i = new Intent (Intent.ACTION_VIEW, u);
            startActivity (i);

    }
}