//package com.example.myapplication;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.widget.Button;
//import android.widget.ImageButton;
//import android.widget.ImageView;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import java.text.NumberFormat;
//import java.util.Locale;
//
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class chitietsanpham extends AppCompatActivity {
//
//    private Button addToCartBtn;
//    private ImageView detailImage, backBtn;
//    private TextView detailName, detailPrice;
//
//    private ImageButton addToCartButton, vaogiohang;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_chitietsanpham);
//
//        // VIEW
//        addToCartBtn = findViewById(R.id.addToCartBtn);
//        detailImage = findViewById(R.id.detail_image);
//        detailName = findViewById(R.id.detail_name);
//        detailPrice = findViewById(R.id.detail_price);
//        addToCartButton = findViewById(R.id.giohang1);
//        vaogiohang = findViewById(R.id.vaogiohang);
//
//        // BACK
//        backBtn = findViewById(R.id.imageView4);
//        backBtn.setOnClickListener(v -> finish());
//
//        // GET DATA
//        String name = getIntent().getStringExtra("name");
//        int price = getIntent().getIntExtra("price", 0);
//        int imageResId = getIntent().getIntExtra("image", 0);
//
//        // FORMAT VNĐ
//        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
//        String priceVND = format.format(price);
//
//        // SET DATA
//        detailImage.setImageResource(imageResId);
//        detailName.setText(name);
//        detailPrice.setText(priceVND);
//
//        // ADD TO CART ICON
//        addToCartButton.setOnClickListener(v -> addToCart(name, price));
//
//        // XEM GIỎ
//        vaogiohang.setOnClickListener(v -> {
//            Intent intent = new Intent(chitietsanpham.this, giohang.class);
//            startActivity(intent);
//        });
//
//        // BUY NOW
//        addToCartBtn.setOnClickListener(v -> {
//            addToCart(name, price);
//            startActivity(new Intent(chitietsanpham.this, giohang.class));
//        });
//    }
//
//    // ================= ADD TO CART =================
//    private void addToCart(String name, int price) {
//
//        CartItem cartItem = new CartItem(name, price, 1);
//
//        method methods = RetrofitClient.getRetrofitInstance().create(method.class);
//        Call<CartItem> call = methods.addCartItem(cartItem);
//
//        call.enqueue(new Callback<CartItem>() {
//            @Override
//            public void onResponse(Call<CartItem> call, Response<CartItem> response) {
//
//                if (response.isSuccessful()) {
//                    Toast.makeText(chitietsanpham.this,
//                            "Thêm vào giỏ hàng thành công",
//                            Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(chitietsanpham.this,
//                            "Thêm thất bại: " + response.code(),
//                            Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<CartItem> call, Throwable t) {
//                Toast.makeText(chitietsanpham.this,
//                        "Lỗi mạng: " + t.getMessage(),
//                        Toast.LENGTH_SHORT).show();
//            }
//        });
//    }
//
//    // BACK SYSTEM
//    @Override
//    public void onBackPressed() {
//        super.onBackPressed();
//        finish();
//    }
//}


package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class chitietsanpham extends AppCompatActivity {

    private Button addToCartBtn;
    private ImageView detailImage, backBtn;
    private TextView detailName, detailPrice;

    private ImageButton addToCartButton, vaogiohang;

    // 👉 lưu image để dùng lại
    private int imageResId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chitietsanpham);

        // VIEW
        addToCartBtn = findViewById(R.id.addToCartBtn);
        detailImage = findViewById(R.id.detail_image);
        detailName = findViewById(R.id.detail_name);
        detailPrice = findViewById(R.id.detail_price);
        addToCartButton = findViewById(R.id.giohang1);
        vaogiohang = findViewById(R.id.vaogiohang);

        // BACK
        backBtn = findViewById(R.id.imageView4);
        backBtn.setOnClickListener(v -> finish());

        // ================= GET DATA =================
        String name = getIntent().getStringExtra("name");
        int price = getIntent().getIntExtra("price", 0);
        imageResId = getIntent().getIntExtra("image", 0);

        // FORMAT VNĐ
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        String priceVND = format.format(price);

        // SET DATA
        detailImage.setImageResource(imageResId);
        detailName.setText(name);
        detailPrice.setText(priceVND);

        // ================= ADD TO CART =================
        addToCartButton.setOnClickListener(v ->
                addToCart(name, price, imageResId)
        );

        // ================= XEM GIỎ =================
        vaogiohang.setOnClickListener(v -> {
            Intent intent = new Intent(chitietsanpham.this, giohang.class);
            startActivity(intent);
        });

        // ================= BUY NOW =================
        addToCartBtn.setOnClickListener(v -> {
            addToCart(name, price, imageResId);
            startActivity(new Intent(chitietsanpham.this, giohang.class));
        });
    }

    // ================= ADD TO CART =================
    private void addToCart(String name, int price, int imageResId) {

        CartItem cartItem = new CartItem(name, price, 1);

        // 🔥 QUAN TRỌNG NHẤT
        cartItem.setImageResId(imageResId);

        method methods = RetrofitClient.getRetrofitInstance().create(method.class);
        Call<CartItem> call = methods.addCartItem(cartItem);

        call.enqueue(new Callback<CartItem>() {
            @Override
            public void onResponse(Call<CartItem> call, Response<CartItem> response) {

                if (response.isSuccessful()) {
                    Toast.makeText(chitietsanpham.this,
                            "Thêm vào giỏ hàng thành công",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(chitietsanpham.this,
                            "Thêm thất bại: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CartItem> call, Throwable t) {
                Toast.makeText(chitietsanpham.this,
                        "Lỗi mạng: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // BACK SYSTEM
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}