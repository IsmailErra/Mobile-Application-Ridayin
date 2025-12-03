package com.ridayin.costumerental;

public class Costume {
    private String id;
    private String name;
    private double price;
    private String category;
    private boolean isAvailable;
    private String description;

    public Costume(String name, double price, boolean isAvailable) {
        this.name = name;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public Costume(String id, String name, double price, String category, boolean isAvailable, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.isAvailable = isAvailable;
        this.description = description;
    }

    public String getId() {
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

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getDescription() {
        return description;
    }
}