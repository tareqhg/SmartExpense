package com.example.finalproject_smartexpense.models;

public class CategoryReport {

    private String category;
    private double total;

    public CategoryReport(String category, double total) {
        this.category = category;
        this.total = total;
    }

    public String getCategory() {
        return category;
    }

    public double getTotal() {
        return total;
    }
}
