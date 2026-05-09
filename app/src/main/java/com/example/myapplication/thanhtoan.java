package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class thanhtoan extends AppCompatActivity {

    private TextView tongTienText;
    private EditText edtName, edtAddress, edtPhone;
    private Button btnThanhToan;
    private ProgressBar progressBar;
    private RadioGroup radioGroupPayment;

    private List<CartItem> cartItemList;
    private int tongTien = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thanhtoan);

        tongTienText = findViewById(R.id.tongtien);
        edtName = findViewById(R.id.edtName);
        edtAddress = findViewById(R.id.edtAddress);
        edtPhone = findViewById(R.id.edtPhone);
        btnThanhToan = findViewById(R.id.btnThanhToan);
        progressBar = findViewById(R.id.progressBar);
        radioGroupPayment = findViewById(R.id.radioGroupPayment);

        loadCart();

        btnThanhToan.setOnClickListener(v -> validateAndCheckout());
    }

    // ================= LOAD CART =================
    private void loadCart() {

        method methods = RetrofitClient.getRetrofitInstance().create(method.class);

        methods.getCartItems().enqueue(new Callback<List<CartItem>>() {
            @Override
            public void onResponse(Call<List<CartItem>> call, Response<List<CartItem>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    cartItemList = response.body();

                    tongTien = 0;
                    for (CartItem item : cartItemList) {
                        tongTien += item.getPrice() * item.getQuantity();
                    }

                    tongTienText.setText("Tổng tiền: " + formatVND(tongTien));
                }
            }

            @Override
            public void onFailure(Call<List<CartItem>> call, Throwable t) {
                Toast.makeText(thanhtoan.this, "Lỗi tải giỏ hàng", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ================= VALIDATE =================
    private void validateAndCheckout() {

        String name = edtName.getText().toString().trim();
        String address = edtAddress.getText().toString().trim();
        String phone = edtPhone.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            edtName.setError("Nhập tên");
            return;
        }

        if (TextUtils.isEmpty(address)) {
            edtAddress.setError("Nhập địa chỉ");
            return;
        }

        if (phone.length() < 9) {
            edtPhone.setError("SĐT không hợp lệ");
            return;
        }

        thanhToan();
    }

    // ================= THANH TOÁN =================
    private void thanhToan() {

        if (cartItemList == null || cartItemList.isEmpty()) {
            Toast.makeText(this, "Giỏ hàng trống", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnThanhToan.setEnabled(false);

        method methods = RetrofitClient.getRetrofitInstance().create(method.class);

        // 🔥 FIX BUG: đếm số item đã xóa
        AtomicInteger successCount = new AtomicInteger(0);
        int totalItems = cartItemList.size();

        for (CartItem item : cartItemList) {

            methods.deleteCartItem(item.getId()).enqueue(new Callback<Void>() {

                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {

                    if (response.isSuccessful()) {

                        if (successCount.incrementAndGet() == totalItems) {

                            onPaymentSuccess();
                        }

                    } else {
                        onPaymentError();
                    }
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    onPaymentError();
                }
            });
        }
    }

    // ================= SUCCESS =================
    private void onPaymentSuccess() {

        progressBar.setVisibility(View.GONE);
        btnThanhToan.setEnabled(true);

        String paymentMethod = "COD";
        if (radioGroupPayment.getCheckedRadioButtonId() == R.id.radioMomo) {
            paymentMethod = "MOMO";
        }

        Toast.makeText(this,
                "Thanh toán thành công (" + paymentMethod + ")",
                Toast.LENGTH_LONG).show();

        startActivity(new Intent(this, trangchu.class));
        finish();
    }

    // ================= ERROR =================
    private void onPaymentError() {

        progressBar.setVisibility(View.GONE);
        btnThanhToan.setEnabled(true);

        Toast.makeText(this, "Lỗi thanh toán", Toast.LENGTH_SHORT).show();
    }

    // ================= FORMAT =================
    private String formatVND(int price) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        return format.format(price);
    }
}