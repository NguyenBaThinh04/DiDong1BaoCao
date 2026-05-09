//package com.example.myapplication;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.widget.Button;
//import android.widget.ImageView;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.List;
//
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class giohang extends AppCompatActivity {
//
//    private RecyclerView cartRecyclerView;
//    private CartAdapter cartAdapter;
//    private List<CartItem> cartItemList;
//
//    private TextView tongtien;
//    private Button thanhtoan, btnClearCart;
//    private ImageView backBtn;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_giohang);
//
//        // VIEW
//        cartRecyclerView = findViewById(R.id.cartRecyclerView);
//        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
//
//        tongtien = findViewById(R.id.tongtien);
//        thanhtoan = findViewById(R.id.thanhtoan);
//        btnClearCart = findViewById(R.id.btnClearCart);
//        backBtn = findViewById(R.id.backBtn);
//
//        // BACK
//        backBtn.setOnClickListener(v -> finish());
//
//        // THANH TOÁN
//        thanhtoan.setOnClickListener(v -> {
//            Intent intent = new Intent(giohang.this, thanhtoan.class);
//            startActivity(intent);
//        });
//
//        // XÓA GIỎ HÀNG
//        btnClearCart.setOnClickListener(v -> clearCart());
//
//        // LOAD
//        loadCartItems();
//    }
//
//    // ================= LOAD CART =================
//    private void loadCartItems() {
//
//        method api = RetrofitClient.getRetrofitInstance().create(method.class);
//
//        api.getCartItems().enqueue(new Callback<List<CartItem>>() {
//            @Override
//            public void onResponse(Call<List<CartItem>> call, Response<List<CartItem>> response) {
//
//                if (response.isSuccessful() && response.body() != null) {
//
//                    cartItemList = response.body();
//
//                    cartAdapter = new CartAdapter(giohang.this, cartItemList, tongtien);
//                    cartRecyclerView.setAdapter(cartAdapter);
//
//                    updateTotal();
//
//                } else {
//                    Toast.makeText(giohang.this,
//                            "Load thất bại: " + response.code(),
//                            Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<List<CartItem>> call, Throwable t) {
//                Toast.makeText(giohang.this,
//                        "Lỗi mạng: " + t.getMessage(),
//                        Toast.LENGTH_SHORT).show();
//            }
//        });
//    }
//
//    // ================= TỔNG TIỀN =================
//    private void updateTotal() {
//
//        int total = 0;
//
//        if (cartItemList != null) {
//            for (CartItem item : cartItemList) {
//                total += item.getPrice() * item.getQuantity();
//            }
//        }
//
//        tongtien.setText("Tổng tiền: " + total);
//    }
//
//    // ================= XÓA GIỎ HÀNG (FIX 100%) =================
//    private void clearCart() {
//
//        method api = RetrofitClient.getRetrofitInstance().create(method.class);
//
//        if (cartItemList == null || cartItemList.isEmpty()) {
//            Toast.makeText(this, "Giỏ hàng trống", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        for (CartItem item : cartItemList) {
//
//            api.deleteCartItem(String.valueOf(item.getId()))
//                    .enqueue(new Callback<Void>() {
//                        @Override
//                        public void onResponse(Call<Void> call, Response<Void> response) {
//
//                            if (!response.isSuccessful()) {
//                                Toast.makeText(giohang.this,
//                                        "Xóa lỗi item: " + response.code(),
//                                        Toast.LENGTH_SHORT).show();
//                            }
//                        }
//
//                        @Override
//                        public void onFailure(Call<Void> call, Throwable t) {
//                            Toast.makeText(giohang.this,
//                                    "Lỗi xóa: " + t.getMessage(),
//                                    Toast.LENGTH_SHORT).show();
//                        }
//                    });
//        }
//
//        // UI update ngay lập tức
//        cartItemList.clear();
//
//        if (cartAdapter != null) {
//            cartAdapter.notifyDataSetChanged();
//        }
//
//        tongtien.setText("Tổng tiền: 0");
//
//        Toast.makeText(this,
//                "Đã xóa giỏ hàng",
//                Toast.LENGTH_SHORT).show();
//    }
//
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
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class giohang extends AppCompatActivity {

    private RecyclerView cartRecyclerView;
    private CartAdapter cartAdapter;
    private List<CartItem> cartItemList;

    private TextView tongtien;
    private Button thanhtoan, btnClearCart;
    private ImageView backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_giohang);

        cartRecyclerView = findViewById(R.id.cartRecyclerView);
        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        tongtien = findViewById(R.id.tongtien);
        thanhtoan = findViewById(R.id.thanhtoan);
        btnClearCart = findViewById(R.id.btnClearCart);
        backBtn = findViewById(R.id.backBtn);

        backBtn.setOnClickListener(v -> finish());

        thanhtoan.setOnClickListener(v -> {
            startActivity(new Intent(giohang.this, thanhtoan.class));
        });

        btnClearCart.setOnClickListener(v -> clearCart());

        loadCartItems();
    }

    // ================= LOAD CART =================
    private void loadCartItems() {

        method api = RetrofitClient.getRetrofitInstance().create(method.class);

        api.getCartItems().enqueue(new Callback<List<CartItem>>() {
            @Override
            public void onResponse(Call<List<CartItem>> call, Response<List<CartItem>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    cartItemList = response.body();

                    cartAdapter = new CartAdapter(giohang.this, cartItemList, tongtien);
                    cartRecyclerView.setAdapter(cartAdapter);

                    updateTotal();

                } else {
                    Toast.makeText(giohang.this,
                            "Load thất bại: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<CartItem>> call, Throwable t) {
                Toast.makeText(giohang.this,
                        "Lỗi mạng: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ================= FORMAT VNĐ =================
    private String formatVND(int price) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        return format.format(price);
    }

    // ================= TỔNG TIỀN =================
    private void updateTotal() {

        int total = 0;

        if (cartItemList != null) {
            for (CartItem item : cartItemList) {
                total += item.getPrice() * item.getQuantity();
            }
        }

        tongtien.setText("Tổng tiền: " + formatVND(total));
    }

    // ================= XÓA GIỎ HÀNG =================
    private void clearCart() {

        method api = RetrofitClient.getRetrofitInstance().create(method.class);

        if (cartItemList == null || cartItemList.isEmpty()) {
            Toast.makeText(this, "Giỏ hàng trống", Toast.LENGTH_SHORT).show();
            return;
        }

        for (CartItem item : cartItemList) {

            api.deleteCartItem(String.valueOf(item.getId()))
                    .enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                        }
                    });
        }

        cartItemList.clear();

        if (cartAdapter != null) {
            cartAdapter.notifyDataSetChanged();
        }

        tongtien.setText("Tổng tiền: " + formatVND(0));

        Toast.makeText(this, "Đã xóa giỏ hàng", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}