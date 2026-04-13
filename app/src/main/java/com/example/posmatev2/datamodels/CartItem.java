package com.example.posmatev2.datamodels;

public class CartItem {
    private int id;
    private double price;
    private int quantity;
    private String name;

    public CartItem(int id, double price, int quantity) {
        this.id = id;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getName() {
        return name;
    }
}
