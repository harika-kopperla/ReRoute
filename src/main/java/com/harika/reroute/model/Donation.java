package com.harika.reroute.model;

public class Donation {

    private String id;
    private String name;
    private int quantity;
    private int expiryHours;
    private String area;
    private String foodType;

    public Donation(
            String id,
            String name,
            int quantity,
            int expiryHours,
            String area,
            String foodType
    ) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.expiryHours = expiryHours;
        this.area = area;
        this.foodType = foodType;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiryHours() {
        return expiryHours;
    }

    public String getArea() {
        return area;
    }

    public String getFoodType() {
        return foodType;
    }
}
