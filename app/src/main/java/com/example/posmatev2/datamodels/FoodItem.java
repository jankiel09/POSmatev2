package com.example.posmatev2.datamodels;

public class FoodItem {
    private int id;
    private String name;
    private double price;
    private String category;
    private int imageResource;

    public FoodItem(int id, int imageResource, double price, String category, String name) {
        this.id = id;
        this.imageResource = imageResource;
        this.price = price;
        this.category = category;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getImageResource() {
        return imageResource;
    }
}
