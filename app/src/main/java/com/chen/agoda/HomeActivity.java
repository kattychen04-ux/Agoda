package com.chen.agoda;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity extends AppCompatActivity {

    private CardView cardPesawat, cardVila, cardPromo;
    private LinearLayout navPromo;  // ← TAMBAHKAN INI

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Inisialisasi CardView
        cardPesawat = findViewById(R.id.cardPesawat);
        cardVila = findViewById(R.id.cardVila);
        cardPromo = findViewById(R.id.cardPromo);

        // Inisialisasi Bottom Navigation
        navPromo = findViewById(R.id.navPromo);  // ← TAMBAHKAN INI

        // Set OnClickListener untuk CardView
        cardPesawat.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, FlightBookingActivity.class);
            startActivity(intent);
        });

        cardVila.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, VillaApartmentActivity.class);
            startActivity(intent);
        });

        cardPromo.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, CouponActivity.class);
            startActivity(intent);
        });

        // Set OnClickListener untuk Bottom Navigation Promo
        navPromo.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, CouponActivity.class);
            startActivity(intent);
        });  // ← TAMBAHKAN INI
    }
}