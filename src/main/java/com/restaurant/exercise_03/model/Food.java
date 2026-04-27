package com.restaurant.exercise_03.model;

/**
 * POJO đại diện cho một món ăn trong hệ thống RikkeiFood.
 * Dữ liệu được quản lý tạm thời trong bộ nhớ (in-memory).
 */
public class Food {

    private String name;        // Tên món ăn
    private String category;    // Danh mục (Khai vị, Món chính, Tráng miệng, Đồ uống)
    private double price;       // Giá tiền (>= 0)
    private String imagePath;   // Đường dẫn file ảnh đã lưu trên server

    // ----------------------------------------------------------------
    // Constructors
    // ----------------------------------------------------------------

    public Food() {}

    public Food(String name, String category, double price, String imagePath) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.imagePath = imagePath;
    }

    // ----------------------------------------------------------------
    // Getters & Setters
    // ----------------------------------------------------------------

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    // ----------------------------------------------------------------
    // toString — dùng để in thông tin ra console sau khi thêm
    // ----------------------------------------------------------------

    @Override
    public String toString() {
        return "Food{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", imagePath='" + imagePath + '\'' +
                '}';
    }
}
