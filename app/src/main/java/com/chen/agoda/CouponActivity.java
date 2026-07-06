package com.chen.agoda;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CouponActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private Button btnGunakan1, btnGunakan2, btnGunakan3, btnGunakan4, btnGunakan5;
    private Button tabUntukKu, tabPesawat, tabHotel, tabBus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coupon);

        // Inisialisasi views
        btnBack = findViewById(R.id.btnBack);
        btnGunakan1 = findViewById(R.id.btnGunakan1);
        btnGunakan2 = findViewById(R.id.btnGunakan2);
        btnGunakan3 = findViewById(R.id.btnGunakan3);
        btnGunakan4 = findViewById(R.id.btnGunakan4);
        btnGunakan5 = findViewById(R.id.btnGunakan5);

        tabUntukKu = findViewById(R.id.tabUntukKu);
        tabPesawat = findViewById(R.id.tabPesawat);
        tabHotel = findViewById(R.id.tabHotel);
        tabBus = findViewById(R.id.tabBus);

        btnBack.setOnClickListener(v -> finish());

        setupCouponButtons();
        setupTabs();
    }

    private void setupCouponButtons() {
        View.OnClickListener useCouponListener = v -> {
            String couponName = "";
            if (v.getId() == R.id.btnGunakan1) {
                couponName = "Kupon Pesanan Pertama";
            } else if (v.getId() == R.id.btnGunakan2) {
                couponName = "Diskon Hotel";
            } else if (v.getId() == R.id.btnGunakan3) {
                couponName = "Kupon Pesanan Ke-2";
            } else if (v.getId() == R.id.btnGunakan4) {
                couponName = "Diskon Promo Agoda";
            } else if (v.getId() == R.id.btnGunakan5) {
                couponName = "Diskon Bus";
            }

            Toast.makeText(this, "Kupon " + couponName + " digunakan!", Toast.LENGTH_SHORT).show();
        };

        btnGunakan1.setOnClickListener(useCouponListener);
        btnGunakan2.setOnClickListener(useCouponListener);
        btnGunakan3.setOnClickListener(useCouponListener);
        btnGunakan4.setOnClickListener(useCouponListener);
        btnGunakan5.setOnClickListener(useCouponListener);
    }

    private void setupTabs() {
        View.OnClickListener tabClickListener = v -> {
            tabUntukKu.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabPesawat.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabHotel.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabBus.setBackgroundResource(R.drawable.bg_tab_inactive);

            if (v.getId() == R.id.tabUntukKu) {
                tabUntukKu.setBackgroundResource(R.drawable.bg_tab_active);
            } else if (v.getId() == R.id.tabPesawat) {
                tabPesawat.setBackgroundResource(R.drawable.bg_tab_active);
            } else if (v.getId() == R.id.tabHotel) {
                tabHotel.setBackgroundResource(R.drawable.bg_tab_active);
            } else if (v.getId() == R.id.tabBus) {
                tabBus.setBackgroundResource(R.drawable.bg_tab_active);
            }
        };

        tabUntukKu.setOnClickListener(tabClickListener);
        tabPesawat.setOnClickListener(tabClickListener);
        tabHotel.setOnClickListener(tabClickListener);
        tabBus.setOnClickListener(tabClickListener);
    }
}