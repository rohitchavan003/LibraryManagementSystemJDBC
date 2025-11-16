package com.model;

public class Book {
    private int id;
    private String name;
    private String author;
    private String category;
    private double price;
    private int qty;

    public Book() {}

    public Book(int id, String name, String author, String category, double price, int qty) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.category = category;
        this.price = price;
        this.qty = qty;
    }

    // ---- Getters & Setters ----

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    
    @Override
    public String toString() {
        return "Book [id=" + id +
                ", name=" + name +
                ", author=" + author +
                ", category=" + category +
                ", price=" + price +
                ", qty=" + qty + "]";
    }
}
