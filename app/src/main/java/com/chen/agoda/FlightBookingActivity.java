package com.chen.agoda;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FlightBookingActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private Button btnLanjut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flight_booking);

        btnBack = findViewById(R.id.btnBack);
        btnLanjut = findViewById(R.id.btnLanjut);

        btnBack.setOnClickListener(v -> finish());

        btnLanjut.setOnClickListener(v -> {
            Toast.makeText(this, "Lanjut ke pembayaran", Toast.LENGTH_SHORT).show();
        });
    }
}
