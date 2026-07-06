package com.chen.agoda;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VillaApartmentActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private Button btnCariKamar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_villa_apartment);

        btnBack = findViewById(R.id.btnBack);
        btnCariKamar = findViewById(R.id.btnCariKamar);

        btnBack.setOnClickListener(v -> finish());

        btnCariKamar.setOnClickListener(v -> {
            Toast.makeText(this, "Mencari kamar...", Toast.LENGTH_SHORT).show();
        });
    }
}