//package com.example.myapplication;
//
//
//public class Person {
//    private String name;
//    private String price;
//    private int imageResource;
//    private String category;
//
//    public Person(String name, String price, int imageResource, String category) {
//        this.name = name;
//        this.price = price;
//        this.imageResource = imageResource;
//        this.category = category;
//    }
//
//    // Getters và setters
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getPrice() {
//        return price;
//    }
//
//    public void setPrice(String price) {
//        this.price = price;
//    }
//
//    public int getImageResource() {
//        return imageResource;
//    }
//
//    public void setImageResource(int imageResource) {
//        this.imageResource = imageResource;
//    }
//
//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }
//}
//
//
//

package com.example.myapplication;

public class Person {

    private String name;
    private int price; // 💰 đổi sang int (VNĐ)
    private int imageResource;
    private String category;

    public Person(String name, int price, int imageResource, String category) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
        this.category = category;
    }

    // ================= GETTER / SETTER =================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getImageResource() {
        return imageResource;
    }

    public void setImageResource(int imageResource) {
        this.imageResource = imageResource;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
