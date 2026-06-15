package com.example.lab8b;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PlaceDetailActivity extends AppCompatActivity {

    TextView txtName, txtAddress, txtPhone,
            txtRating, txtWebsite, txtOpenNow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_detail);

        txtName = findViewById(R.id.txtName);
        txtAddress = findViewById(R.id.txtAddress);
        txtPhone = findViewById(R.id.txtPhone);
        txtRating = findViewById(R.id.txtRating);
        txtWebsite = findViewById(R.id.txtWebsite);
        txtOpenNow = findViewById(R.id.txtOpenNow);

        // Dummy data sementara
        txtName.setText("SMK Sultan Salahuddin Abdul Aziz Shah");
        txtAddress.setText("Jalan Bunga Mawar 2/5, Shah Alam");
        txtPhone.setText("0355198404");
        txtRating.setText("Rating: 4.5");
        txtWebsite.setText("https://www.google.com");
        txtOpenNow.setText("Open");

        // Phone clickable
        txtPhone.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + txtPhone.getText().toString())
            );

            startActivity(intent);
        });

        // Website clickable
        txtWebsite.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(txtWebsite.getText().toString())
            );

            startActivity(intent);
        });

        // Address clickable
        txtAddress.setOnClickListener(v -> {

            Uri gmmIntentUri = Uri.parse(
                    "geo:0,0?q=" +
                            Uri.encode(txtAddress.getText().toString())
            );

            Intent mapIntent =
                    new Intent(Intent.ACTION_VIEW, gmmIntentUri);

            mapIntent.setPackage("com.google.android.apps.maps");

            startActivity(mapIntent);
        });
    }
}