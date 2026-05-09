package com.example.myapplication;

import java.util.List;


import retrofit2.Call;
import retrofit2.http.*;

import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Field;
import retrofit2.http.DELETE;
import retrofit2.http.Path;
import retrofit2.http.FormUrlEncoded;

public interface method {

        // ✅ ĐĂNG KÝ (LƯU USER)
        @FormUrlEncoded
        @POST("user")
        Call<User> saveUserToMockAPI(
                @Field("name") String name,
                @Field("email") String email,
                @Field("password") String password
        );

        // ✅ LẤY DANH SÁCH USER (để login)
        @GET("user")
        Call<List<User>> getUsers();

        // 🛒 CART
        @POST("cart")
        Call<CartItem> addCartItem(@Body CartItem cartItem);


        @GET("cart")
        Call<List<CartItem>> getCartItems();

        @POST("cart")
        Call<Void> resetCart();

        // Lấy giỏ hàng
        // Xóa từng item (quan trọng nhất)
        @DELETE("cart/{id}")
        Call<Void> deleteCartItem(@Path("id") String id);

        // 🔥 QUAN TRỌNG NHẤT (FIX BUG)
        @PUT("cart/{id}")
        Call<CartItem> updateCartItem(
                @Path("id") String id,
                @Body CartItem cartItem
        );
}


