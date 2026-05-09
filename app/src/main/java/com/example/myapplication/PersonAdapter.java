//package com.example.myapplication;
//
////import android.view.LayoutInflater;
////import android.view.View;
////import android.view.ViewGroup;
////import android.widget.ArrayAdapter;
////import android.content.Context;
////import android.widget.ImageView;
////import android.widget.TextView;
////
////import androidx.annotation.NonNull;
////import androidx.annotation.Nullable;
////
////import java.util.ArrayList;
////
////public class PersonAdapter extends ArrayAdapter<Person> {
////    private Context mContext;
////    private int mResource;
////
////
////    public PersonAdapter(@NonNull Context context, int resource,@NonNull ArrayList<Person> objects){
////        super(context,resource,objects);
////        this.mContext=context;
////        this.mResource=resource;
////    }
////    @NonNull
////    @Override
////    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent)
////    {
////        LayoutInflater layoutInflater= LayoutInflater.from(mContext);
////        convertView=layoutInflater.inflate(mResource,parent,false);
////        ImageView imageView=convertView.findViewById(R.id.image);
////        TextView txtName=convertView.findViewById(R.id.txtName);
////        TextView txtDes=convertView.findViewById(R.id.txtDes);
////        imageView.setImageResource(getItem(position).getImage());
////        txtName.setText(getItem(position).getName());
////        txtDes.setText(getItem(position).getDes());
////
////        return convertView;
////    }
////}
//
//
//import android.content.Context;
//import android.content.Intent;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.BaseAdapter;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import java.util.List;
//
//public class PersonAdapter extends BaseAdapter {
//    private Context context;
//    private List<Person> productList;
//
//    public PersonAdapter(Context context, List<Person> productList) {
//        this.context = context;
//        this.productList = productList;
//    }
//
//    @Override
//    public int getCount() {
//        return productList.size();
//    }
//
//    @Override
//    public Object getItem(int position) {
//        return productList.get(position);
//    }
//
//    @Override
//    public long getItemId(int position) {
//        return position;
//    }
//
//    @Override
//    public View getView(int position, View convertView, ViewGroup parent) {
//        if (convertView == null) {
//            convertView = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
//        }
//
//        Person person = productList.get(position);
//
//        ImageView productImage = convertView.findViewById(R.id.product_image);
//        TextView productName = convertView.findViewById(R.id.product_name);
//        TextView productPrice = convertView.findViewById(R.id.product_price);
//
//        productImage.setImageResource(person.getImageResource());
//        productName.setText(person.getName());
//        productPrice.setText(person.getPrice());
//
//        // Bắt sự kiện nhấn vào item
//        convertView.setOnClickListener(v -> {
//            Intent intent = new Intent(context, chitietsanpham.class);
//
//            intent.putExtra("name", person.getName());
//            intent.putExtra("price", person.getPrice());
//            intent.putExtra("image", person.getImageResource());
////            intent.putExtra("description", person.getDescription()); // Assuming you have a description field in Product class
//            context.startActivity(intent);
//        });
//
//        return convertView;
//    }
//}
//

package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PersonAdapter extends BaseAdapter {

    private Context context;
    private List<Person> productList;

    public PersonAdapter(Context context, List<Person> productList) {
        this.context = context;
        this.productList = productList;
    }

    @Override
    public int getCount() {
        return productList.size();
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    // 💰 format VNĐ
    private String formatVND(int price) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        return format.format(price);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_product, parent, false);
        }

        Person person = productList.get(position);

        ImageView productImage = convertView.findViewById(R.id.product_image);
        TextView productName = convertView.findViewById(R.id.product_name);
        TextView productPrice = convertView.findViewById(R.id.product_price);

        productImage.setImageResource(person.getImageResource());
        productName.setText(person.getName());

        // 🔥 FIX QUAN TRỌNG: hiển thị VNĐ
        productPrice.setText(formatVND(person.getPrice()));

        // ================= CLICK ITEM =================
        convertView.setOnClickListener(v -> {

            Intent intent = new Intent(context, chitietsanpham.class);

            intent.putExtra("name", person.getName());
            intent.putExtra("price", person.getPrice()); // gửi int luôn
            intent.putExtra("image", person.getImageResource());

            context.startActivity(intent);
        });

        return convertView;
    }
}