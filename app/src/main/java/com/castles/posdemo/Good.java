package com.castles.posdemo;

public class Good {
    private int drawableId;
    private String description;
    private double price;
    private int quantity;

    public Good(int drawableId, String description, double price) {
        this.drawableId = drawableId;
        this.description = description;
        this.price = price;
    }

    public int getDrawableId() {
        return drawableId;
    }

    public void setDrawableId(int drawableId) {
        this.drawableId = drawableId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
