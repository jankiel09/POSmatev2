package com.example.posmatev2.datamodels;

public class OrderItem {
    private int id;
    private String details;
    private String status;
    private String date;

    public OrderItem(int id, String details, String status, String date) {
        this.id = id;
        this.details = details;
        this.status = status;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getDetails() {
        return details;
    }

    public String getStatus() {
        return status;
    }

    public String getDate() {
        return date;
    }
}
