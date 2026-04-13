package com.example.posmatev2.datamodels;

public class CategoryItem {
    private String name;
    private int imageResource;

    public CategoryItem(String name, int imageResource) {
        this.name = name;
        this.imageResource = imageResource;
    }

    public int getImageResource() {
        return imageResource;
    }

    public String getName() {
        return name;
    }
}
