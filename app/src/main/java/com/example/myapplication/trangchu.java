//package com.example.myapplication;
//
////import android.content.Intent;
////import android.os.Bundle;
////import android.view.View;
////import android.widget.AdapterView;
////import android.widget.ListView;
////import android.widget.SearchView;
////
////import androidx.activity.EdgeToEdge;
////import androidx.appcompat.app.AppCompatActivity;
////import androidx.core.graphics.Insets;
////import androidx.core.view.ViewCompat;
////import androidx.core.view.WindowInsetsCompat;
////import androidx.recyclerview.widget.LinearLayoutManager;
////import androidx.recyclerview.widget.RecyclerView;
////
////import java.util.ArrayList;
////
////public class trangchu extends AppCompatActivity {
////    ListView listView;
////
////
////    @Override
////    protected void onCreate(Bundle savedInstanceState) {
////        super.onCreate(savedInstanceState);
////        EdgeToEdge.enable(this);
////        setContentView(R.layout.activity_trangchu);
////
////
////
////
////        listView=findViewById(R.id.my_listview);
////
////
////        ArrayList<Person> arrayList=new ArrayList<>();
////        arrayList.add(new Person(R.drawable.iphone13,"IPhone 13","2024"));
////        arrayList.add(new Person(R.drawable.iphone15,"IPhone 15","2024"));
////        arrayList.add(new Person(R.drawable.iphonexsmax,"IPhone SX Max","2024"));
////        arrayList.add(new Person(R.drawable.pcchothu,"Pc Thủ","2024"));
////        arrayList.add(new Person(R.drawable.pccocap ,"Pc Bọ Cạp","2024")) ;
////        arrayList.add(new Person(R.drawable.pcmonitor ,"Pc Monitor","2024")) ;
////        arrayList.add(new Person(R.drawable.taiconmeo ,"Tai Nghe Con Mèo","2024")) ;
////        arrayList.add(new Person(R.drawable.taigaming ,"Tai Nghe Gaming","2024")) ;
////        arrayList.add(new Person(R.drawable.taycam3,"Tai Nghe Sonny","2024")) ;
////        arrayList.add(new Person(R.drawable.taycam1 ,"Tay Cầm Game S1","2024")) ;
////        arrayList.add(new Person(R.drawable.taycam2 ,"Tay Cầm Game S2","2024")) ;
////        arrayList.add(new Person(R.drawable.taycam3 ,"Tay Cầm Game S3","2024")) ;
////
////
////        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
////            @Override
////            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
////                // Lấy thông tin của sản phẩm được chọn
////                Person selectedPerson = arrayList.get(position);
////
////                // Tạo Intent để chuyển sang activity chi tiết sản phẩm
//////                Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
////////
//////                startActivity(intent);
////            }
////        });
////
////
////
////
////        PersonAdapter personAdapter=new PersonAdapter(this,R.layout.list_row,arrayList);
////        listView.setAdapter(personAdapter);
////
////
////
////
////
////        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
////            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
////            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
////            return insets;
////        });
////    }
////}
//
//
//import android.annotation.SuppressLint;
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.AdapterView;
//import android.widget.Button;
//import android.widget.ImageButton;
//import android.widget.ListView;
//import android.widget.SearchView;
//
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class trangchu extends AppCompatActivity {
//    ListView listView;
//
//    private PersonAdapter personAdapter;
//    private List<Person> productList;
//    private List<Person> filteredProductList;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_trangchu);
//
//        // Khởi tạo product list
//        productList = new ArrayList<>();
//        filteredProductList = new ArrayList<>();
//        populateProductList();
//
//        // Cài đặt listview
//        listView = findViewById(R.id.my_listview);
//        personAdapter = new PersonAdapter(this, filteredProductList);
//        listView.setAdapter(personAdapter);
//
//        // Cài đặt SearchView
//        SearchView searchView = findViewById(R.id.search_view);
//        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
//            @Override
//            public boolean onQueryTextSubmit(String query) {
//                filterProducts(query);
//                return false;
//            }
//
//            @Override
//            public boolean onQueryTextChange(String newText) {
//                filterProducts(newText);
//                return false;
//            }
//        });
//
//        // Hiển thị tất cả sản phẩm ban đầu
//        filterProducts("");
//
//        // Cài đặt các nút danh mục
//        ImageButton buttonCategory1 = findViewById(R.id.buttonCategory1);
//        ImageButton buttonCategory2 = findViewById(R.id.buttonCategory2);
//        ImageButton buttonCategory3 = findViewById(R.id.buttonCategory3);
//        ImageButton buttonCategory4 = findViewById(R.id.buttonCategory4);
////
//        buttonCategory1.setOnClickListener(v -> filterProductsByCategory("Danh mục 1"));
//        buttonCategory2.setOnClickListener(v -> filterProductsByCategory("Danh mục 2"));
//        buttonCategory3.setOnClickListener(v -> filterProductsByCategory("Danh mục 3"));
//        buttonCategory4.setOnClickListener(v -> filterProductsByCategory("Danh mục 4"));
//
//
//
//
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//    }
//
//    private void populateProductList() {
//        // Thêm các sản phẩm mẫu
//        productList.add(new Person( "IPhone 13","$10.00",R.drawable.iphone13,"Danh mục 2"));
//        productList.add(new Person( "IPhone 15","$50.00",R.drawable.iphone15,"Danh mục 2"));
//        productList.add(new Person( "IPhone XS MAX","$60.00",R.drawable.iphonexsmax,"Danh mục 2"));
//        productList.add(new Person( "Pc Thủ","$20.00",R.drawable.pcchothu,"Danh mục 1"));
//        productList.add(new Person( "Pc Bọ Cạp","$80.00",R.drawable.pccocap,"Danh mục 1"));
//        productList.add(new Person( "Pc Monitor","$30.00",R.drawable.pcmonitor,"Danh mục 1"));
//        productList.add(new Person( "Tai Nghe Mèo","$70.00",R.drawable.taiconmeo,"Danh mục 3"));
//        productList.add(new Person( "Tai Nghe Gaming","$90.00",R.drawable.taigaming,"Danh mục 3"));
//        productList.add(new Person( "Tai Nghe Sonny","$10.00",R.drawable.taisonny,"Danh mục 3"));
//        productList.add(new Person( "Tay Cầm Game S1","$30.00",R.drawable.taycam1,"Danh mục 4"));
//        productList.add(new Person( "Tay Cầm Game S2","$60.00",R.drawable.taycam2,"Danh mục 4"));
//        productList.add(new Person( "Tay Cầm Game S3","$70.00",R.drawable.taycam3,"Danh mục 4"));
//
//
//
//
//        // Thêm nhiều sản phẩm nếu cần
//    }
//
//    private void filterProducts(String query) {
//        filteredProductList.clear();
//        if (query.isEmpty()) {
//            filteredProductList.addAll(productList);
//        } else {
//            for (Person person : productList) {
//                if (person.getName().toLowerCase().contains(query.toLowerCase())) {
//                    filteredProductList.add(person);
//                }
//            }
//        }
//        personAdapter.notifyDataSetChanged();
//    }
//
//   private void filterProductsByCategory(String category) {
//       filteredProductList.clear();
//       for (Person person : productList) {
//           if (person.getCategory().equals(category)) {
//                filteredProductList.add(person);
//           }
//       }
//       personAdapter.notifyDataSetChanged();
//   }
//}
//
//
//
//
//



package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import android.content.Intent;
import android.widget.LinearLayout;
public class trangchu extends AppCompatActivity {

    ListView listView;
    private PersonAdapter personAdapter;
    private List<Person> productList;
    private List<Person> filteredProductList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trangchu);

        // Khởi tạo list
        productList = new ArrayList<>();
        filteredProductList = new ArrayList<>();
        populateProductList();
        LinearLayout btnProfile = findViewById(R.id.btnProfile);

        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(trangchu.this, ProfileActivity.class);
            startActivity(intent);
        });

        LinearLayout btnCart = findViewById(R.id.btnCart);

        btnCart.setOnClickListener(v -> {
            Intent intent = new Intent(trangchu.this, giohang.class);
            startActivity(intent);
        });
        // ListView
        listView = findViewById(R.id.my_listview);
        personAdapter = new PersonAdapter(this, filteredProductList);
        listView.setAdapter(personAdapter);

        // Search
        SearchView searchView = findViewById(R.id.search_view);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterProducts(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterProducts(newText);
                return false;
            }
        });

        // Hiển thị tất cả ban đầu
        filterProducts("");

        // Button danh mục
        ImageButton buttonCategory1 = findViewById(R.id.buttonCategory1);
        ImageButton buttonCategory2 = findViewById(R.id.buttonCategory2);
        ImageButton buttonCategory3 = findViewById(R.id.buttonCategory3);
        ImageButton buttonCategory4 = findViewById(R.id.buttonCategory4);

        buttonCategory1.setOnClickListener(v -> filterProductsByCategory("Danh mục 1"));
        buttonCategory2.setOnClickListener(v -> filterProductsByCategory("Danh mục 2"));
        buttonCategory3.setOnClickListener(v -> filterProductsByCategory("Danh mục 3"));
        buttonCategory4.setOnClickListener(v -> filterProductsByCategory("Danh mục 4"));

        // Insets (full màn hình)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // ==============================
    // DATA
    // ==============================
    private void populateProductList() {
        productList.add(new Person("IPhone 13", 10000000, R.drawable.iphone13, "Danh mục 2"));
        productList.add(new Person("IPhone 15", 25000000, R.drawable.iphone15, "Danh mục 2"));
        productList.add(new Person("IPhone XS MAX", 12000000, R.drawable.iphonexsmax, "Danh mục 2"));

        productList.add(new Person("Pc Thủ", 15000000, R.drawable.pcchothu, "Danh mục 1"));
        productList.add(new Person("Pc Bọ Cạp", 30000000, R.drawable.pccocap, "Danh mục 1"));
        productList.add(new Person("Pc Monitor", 8000000, R.drawable.pcmonitor, "Danh mục 1"));

        productList.add(new Person("Tai Nghe Mèo", 500000, R.drawable.taiconmeo, "Danh mục 3"));
        productList.add(new Person("Tai Nghe Gaming", 1200000, R.drawable.taigaming, "Danh mục 3"));
        productList.add(new Person("Tai Nghe Sony", 900000, R.drawable.taisonny, "Danh mục 3"));

        productList.add(new Person("Tay Cầm Game S1", 700000, R.drawable.taycam1, "Danh mục 4"));
        productList.add(new Person("Tay Cầm Game S2", 1200000, R.drawable.taycam2, "Danh mục 4"));
        productList.add(new Person("Tay Cầm Game S3", 1500000, R.drawable.taycam3, "Danh mục 4"));
    }

    // ==============================
    // SEARCH
    // ==============================
    private void filterProducts(String query) {
        filteredProductList.clear();

        if (query.isEmpty()) {
            filteredProductList.addAll(productList);
        } else {
            for (Person p : productList) {
                if (p.getName().toLowerCase().contains(query.toLowerCase())) {
                    filteredProductList.add(p);
                }
            }
        }

        personAdapter.notifyDataSetChanged();
    }

    // ==============================
    // FILTER CATEGORY
    // ==============================
    private void filterProductsByCategory(String category) {
        filteredProductList.clear();

        for (Person p : productList) {
            if (p.getCategory().equals(category)) {
                filteredProductList.add(p);
            }
        }

        personAdapter.notifyDataSetChanged();
    }
}
