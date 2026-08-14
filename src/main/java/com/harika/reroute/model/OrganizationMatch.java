package com.harika.reroute.model;

public class OrganizationMatch {

    private String name;
    private int capacity;
    private String area;
    private String foodType;
    public OrganizationMatch(String name, int capacity, String area, String foodType) {
        this.name = name;
        this.capacity = capacity;
        this.area = area;
        this.foodType = foodType;
    }
    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getArea() {
        return area;
    }

    public String getFoodType() {
        return foodType;
    }

}