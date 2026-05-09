package com.example.myapplication;

//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//public class MainActivity2 extends AppCompatActivity {
//    private Button btnthoat;
//    private  Button btndk2;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main2);
//
//        Button btnthoat = findViewById(R.id.btnthoat);
//        Button btndk2 = findViewById(R.id.btndk2);
//
//
//        btnthoat.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MainActivity2.this, MainActivity.class);
//                startActivity(intent);
//            }
//        });
//
//        btndk2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MainActivity2.this, MainActivity5.class);
//                startActivity(intent);
//            }
//        });
//
//
//
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//    }
//}


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity2 extends AppCompatActivity {

    EditText editTextUsername, editTextPassword;
    Button Register, buttonBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        editTextUsername = findViewById(R.id.editTextTextEmailAddress3);
        editTextPassword = findViewById(R.id.editTextTextPassword2);
        Register = findViewById(R.id.btndk2);
        buttonBackToLogin = findViewById(R.id.btnthoat);

        Register.setOnClickListener(view -> {

            String name = editTextUsername.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            if (name.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            registerUser(name, password);
        });

        buttonBackToLogin.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity2.this, MainActivity.class));
        });
    }

    // ✅ GỌI API LƯU USER
    private void registerUser(String name, String password) {

        method methods = RetrofitClient.getRetrofitInstance().create(method.class);

        Call<User> call = methods.saveUserToMockAPI(name, "", password);

        call.enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {

                if (response.isSuccessful()) {

                    Toast.makeText(MainActivity2.this,
                            "Đăng ký thành công",
                            Toast.LENGTH_SHORT).show();

                    // 👉 quay về login
                    startActivity(new Intent(MainActivity2.this, MainActivity.class));

                } else {
                    Toast.makeText(MainActivity2.this,
                            "Đăng ký thất bại",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                Toast.makeText(MainActivity2.this,
                        "Lỗi kết nối",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}