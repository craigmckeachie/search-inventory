package com.pluralsight;

import java.util.ArrayList;

public class Item {
    private String name;
    private int itemId;
    private double price;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void createItem(String name, int id, double price){

    }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", itemId=" + itemId +
                ", price=" + price +
                '}';
    }
}
