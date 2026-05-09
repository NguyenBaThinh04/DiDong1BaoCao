package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText editTextUsername, editTextPassword;
    Button buttonLogin, buttonRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextUsername = findViewById(R.id.btnemail);
        editTextPassword = findViewById(R.id.btnpass);
        buttonLogin = findViewById(R.id.btndangnhap);
        buttonRegister = findViewById(R.id.btndangky);

        buttonLogin.setOnClickListener(v -> {

            String name = editTextUsername.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Hãy nhập tên", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.isEmpty()) {
                Toast.makeText(this, "Hãy nhập mật khẩu", Toast.LENGTH_SHORT).show();
                return;
            }

            // 👉 GỌI LOGIN MỚI
            login(name, password);
        });

        buttonRegister.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, MainActivity2.class));
        });
    }

    // ✅ LOGIN ĐÃ FIX
    private void login(String name, String password) {

        method methods = RetrofitClient.getRetrofitInstance().create(method.class);

        // 👉 LẤY TOÀN BỘ USER
        Call<List<User>> call = methods.getUsers();

        call.enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    List<User> users = response.body();
                    boolean isLoginSuccess = false;

                    for (User user : users) {

                        // 👉 CHECK ĐÚNG TÀI KHOẢN
                        if (user.getName().equals(name) &&
                                user.getPassword().equals(password)) {

                            isLoginSuccess = true;

                            Toast.makeText(MainActivity.this,
                                    "Xin chào " + user.getName(),
                                    Toast.LENGTH_SHORT).show();

                            Log.d("LOGIN", "Thành công: " + user.getName());

                            startActivity(new Intent(MainActivity.this, trangchu.class));
                            break;
                        }
                    }

                    // ❌ KHÔNG KHỚP
                    if (!isLoginSuccess) {
                        Toast.makeText(MainActivity.this,
                                "Sai tài khoản hoặc mật khẩu",
                                Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(MainActivity.this,
                            "Lỗi server",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                Toast.makeText(MainActivity.this,
                        "Lỗi kết nối",
                        Toast.LENGTH_SHORT).show();

                Log.e("LOGIN ERROR", t.getMessage());
            }
        });
    }
}