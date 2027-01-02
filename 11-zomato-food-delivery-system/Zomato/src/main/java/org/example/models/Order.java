
package org.example.models;

import org.example.strategies.PaymentStrategy;
import java.util.List;

public class Order {

    protected static int nextOrderId = 0;

    protected int orderId;
    protected Users users;
    protected Restaurant restaurant;
    protected List<MenuItems> menuItems;
    protected PaymentStrategy paymentStrategy;
    protected double totalPrice;
    protected String scheduled;

    public Order() {
        this.orderId = ++nextOrderId;
    }

    // FIXED: Made public for TomatoApp
    public boolean processPayment() {

        if (paymentStrategy != null) {
            return paymentStrategy.pay(totalPrice);
        }

        System.out.println("Please choose a payment mode first.");
        return false;
    }

    public String getType() {
        return "Order";
    }

    public int getOrderId() {
        return orderId;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public List<MenuItems> getMenuItems() {
        return menuItems;
    }

    public void setMenuItems(List<MenuItems> menuItems) {
        this.menuItems = menuItems; // FIXED: Previously missing
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getScheduled() {
        return scheduled;
    }

    public void setScheduled(String scheduled) {
        this.scheduled = scheduled;
    }
}
