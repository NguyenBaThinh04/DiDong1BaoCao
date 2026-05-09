//package com.example.myapplication;
//
//import android.content.Context;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.Button;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.List;
//
//public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {
//
//    private Context context;
//    private List<CartItem> cartItemList;
//    private TextView tongtien;
//
//    public CartAdapter(Context context, List<CartItem> cartItemList, TextView tongtien) {
//        this.context = context;
//        this.cartItemList = cartItemList;
//        this.tongtien = tongtien;
//    }
//
//    @NonNull
//    @Override
//    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(context).inflate(R.layout.cart_item, parent, false);
//        return new CartViewHolder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
//
//        CartItem cartItem = cartItemList.get(position);
//
//        holder.productName.setText(cartItem.getName());
//
//        // 👉 FIX: price là int
//        holder.productPrice.setText(String.valueOf(cartItem.getPrice()));
//
//        // 👉 Không dùng image từ API → set tạm
//        holder.productImage.setImageResource(R.drawable.ic_launcher_foreground);
//
//        holder.productQuantity.setText(String.valueOf(cartItem.getQuantity()));
//
//        // ➖ Giảm
//        holder.decreaseQuantity.setOnClickListener(v -> {
//            int quantity = cartItem.getQuantity();
//
//            if (quantity > 1) {
//                quantity--;
//                cartItem.setQuantity(quantity);
//                holder.productQuantity.setText(String.valueOf(quantity));
//                updateTotalPrice();
//            }
//        });
//
//        // ➕ Tăng
//        holder.increaseQuantity.setOnClickListener(v -> {
//            int quantity = cartItem.getQuantity();
//
//            quantity++;
//            cartItem.setQuantity(quantity);
//            holder.productQuantity.setText(String.valueOf(quantity));
//            updateTotalPrice();
//        });
//    }
//
//    @Override
//    public int getItemCount() {
//        return cartItemList.size();
//    }
//
//    public static class CartViewHolder extends RecyclerView.ViewHolder {
//
//        ImageView productImage;
//        TextView productName, productPrice, productQuantity;
//        Button decreaseQuantity, increaseQuantity;
//
//        public CartViewHolder(@NonNull View itemView) {
//            super(itemView);
//
//            productImage = itemView.findViewById(R.id.product_image);
//            productName = itemView.findViewById(R.id.product_name);
//            productPrice = itemView.findViewById(R.id.product_price);
//            productQuantity = itemView.findViewById(R.id.product_quantity);
//            decreaseQuantity = itemView.findViewById(R.id.decrease_quantity);
//            increaseQuantity = itemView.findViewById(R.id.increase_quantity);
//        }
//    }
//
//    // 💰 TÍNH TỔNG TIỀN
//    private void updateTotalPrice() {
//        int total = 0;
//
//        for (CartItem item : cartItemList) {
//            total += item.getPrice() * item.getQuantity();
//        }
//
//        tongtien.setText("Tổng tiền: " + total);
//    }
//}

package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context context;
    private List<CartItem> cartItemList;
    private TextView tongtien;

    public CartAdapter(Context context, List<CartItem> cartItemList, TextView tongtien) {
        this.context = context;
        this.cartItemList = cartItemList;
        this.tongtien = tongtien;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.cart_item, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {

        CartItem item = cartItemList.get(position);

        holder.productName.setText(item.getName());
        holder.productPrice.setText(formatVND(item.getPrice()));
        holder.productQuantity.setText(String.valueOf(item.getQuantity()));

        // ảnh
        holder.productImage.setImageResource(getImageByName(item.getName()));

        method api = RetrofitClient.getRetrofitInstance().create(method.class);

        // ➕ TĂNG
        holder.increaseQuantity.setOnClickListener(v -> {

            int newQuantity = item.getQuantity() + 1;

            item.setQuantity(newQuantity);

            api.updateCartItem(item.getId(), item)
                    .enqueue(new Callback<CartItem>() {
                        @Override
                        public void onResponse(Call<CartItem> call, Response<CartItem> response) {

                            if (response.isSuccessful()) {
                                holder.productQuantity.setText(String.valueOf(newQuantity));
                                updateTotalPrice();
                            }
                        }

                        @Override
                        public void onFailure(Call<CartItem> call, Throwable t) {

                        }
                    });
        });

        // ➖ GIẢM
        holder.decreaseQuantity.setOnClickListener(v -> {

            if (item.getQuantity() > 1) {

                int newQuantity = item.getQuantity() - 1;

                item.setQuantity(newQuantity);

                api.updateCartItem(item.getId(), item)
                        .enqueue(new Callback<CartItem>() {
                            @Override
                            public void onResponse(Call<CartItem> call, Response<CartItem> response) {

                                if (response.isSuccessful()) {
                                    holder.productQuantity.setText(String.valueOf(newQuantity));
                                    updateTotalPrice();
                                }
                            }

                            @Override
                            public void onFailure(Call<CartItem> call, Throwable t) {

                            }
                        });
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItemList.size();
    }

    // ===== MAP ẢNH =====
    private int getImageByName(String name) {
        switch (name) {
            case "IPhone 13": return R.drawable.iphone13;
            case "IPhone 15": return R.drawable.iphone15;
            case "IPhone XS MAX": return R.drawable.iphonexsmax;
            case "Pc Thủ": return R.drawable.pcchothu;
            case "Pc Bọ Cạp": return R.drawable.pccocap;
            case "Pc Monitor": return R.drawable.pcmonitor;
            case "Tai Nghe Mèo": return R.drawable.taiconmeo;
            case "Tai Nghe Gaming": return R.drawable.taigaming;
            case "Tai Nghe Sony": return R.drawable.taisonny;
            case "Tay Cầm Game S1": return R.drawable.taycam1;
            case "Tay Cầm Game S2": return R.drawable.taycam2;
            case "Tay Cầm Game S3": return R.drawable.taycam3;
            default: return R.drawable.ic_launcher_background;
        }
    }

    private String formatVND(int price) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        return format.format(price);
    }

    private void updateTotalPrice() {
        int total = 0;
        for (CartItem item : cartItemList) {
            total += item.getPrice() * item.getQuantity();
        }
        tongtien.setText("Tổng tiền: " + formatVND(total));
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {

        ImageView productImage, decreaseQuantity, increaseQuantity;
        TextView productName, productPrice, productQuantity;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);

            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productPrice = itemView.findViewById(R.id.product_price);
            productQuantity = itemView.findViewById(R.id.product_quantity);
            decreaseQuantity = itemView.findViewById(R.id.decrease_quantity);
            increaseQuantity = itemView.findViewById(R.id.increase_quantity);
        }
    }
}