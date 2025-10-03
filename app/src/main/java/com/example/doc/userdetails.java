package com.example.doc;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class userdetails extends AppCompatActivity {

    private static final int SMS_PERMISSION_CODE = 100;
    private static final String FIXED_PHONE_NUMBER = "9182357157"; // Replace with the actual phone number

    private EditText name;
    private EditText phone;
    private EditText email;
    private EditText address;
    private Button donate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_userdetails);

        name = findViewById(R.id.name);
        phone = findViewById(R.id.phone);
        email = findViewById(R.id.email);
        address = findViewById(R.id.address);
        donate = findViewById(R.id.donate);

        donate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String detail1 =name.getText().toString();
                String detail2 = phone.getText().toString();
                String detail3 = email.getText().toString();
                String detail4 = address.getText().toString();

                sendSMS(detail1, detail2, detail3, detail4);
            }
        });

        // Request SMS permission
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, SMS_PERMISSION_CODE);
        }
    }

    private void sendSMS(String detail1, String detail2, String detail3, String detail4) {
        SmsManager smsManager = SmsManager.getDefault();
        String message = "Donor Name: " + detail1 + "\n" +
                "Phone No: " + detail2 + "\n" +
                "Email: " + detail3 + "\n" +
                "Address: " + detail4;

        try {
            smsManager.sendTextMessage(FIXED_PHONE_NUMBER, null, message, null, null);
            Toast.makeText(this, "Message sent!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Failed to send message: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == SMS_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "SMS permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "SMS permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
