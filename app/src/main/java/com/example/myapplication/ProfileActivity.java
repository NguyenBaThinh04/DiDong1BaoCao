package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private LinearLayout btnDonHang, btnDiaChi, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        btnDonHang = findViewById(R.id.btnDonHang);
        btnDiaChi = findViewById(R.id.btnDiaChi);
        btnLogout = findViewById(R.id.btnLogout);

        btnDonHang.setOnClickListener(v ->
                Toast.makeText(this, "Xem đơn hàng", Toast.LENGTH_SHORT).show()
        );

        btnDiaChi.setOnClickListener(v ->
                startActivity(new Intent(this, thanhtoan.class))
        );

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Đã đăng xuất", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}