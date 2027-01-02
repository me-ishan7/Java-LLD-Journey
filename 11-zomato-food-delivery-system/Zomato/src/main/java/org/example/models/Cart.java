
package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private Restaurant restaurant;
    private List<MenuItems> items;

    public Cart() {
        this.restaurant = null;
        this.items = new ArrayList<>(); // FIXED: Initialize list
    }

    public void addToCart(MenuItems item) {
        if (restaurant == null) {
            System.out.println("Please select a restaurant first.");
            return;
        }

        items.add(item);
    }

    public double getTotalCost() {
        double totalCost = 0;

        for (MenuItems item : items) {
            totalCost += item.getDish_price();
        }

        return totalCost;
    }

    public boolean isCartEmpty() {
        return items.isEmpty(); // FIXED
    }

    public void clearCart() {
        items.clear();
    }

    public List<MenuItems> getItems() {
        return items;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
}
