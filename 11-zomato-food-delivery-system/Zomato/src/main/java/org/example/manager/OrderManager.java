
package org.example.managers;

import org.example.models.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private List<Order> orders;

    private static OrderManager instance;

    private OrderManager() {
        orders = new ArrayList<>(); // FIXED
    }

    // Singleton Pattern
    public static OrderManager getInstance() {

        if (instance == null) {
            instance = new OrderManager(); // FIXED
        }

        return instance;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void listOrders() {

        System.out.println("<--------- All Orders ---------->");

        for (Order order : orders) {

            System.out.println(
                    order.getType()
                            + " :: Order For - "
                            + order.getUsers().getName()

                            + "\n | Order ID : "
                            + order.getOrderId()

                            + "\n | Total : ₹"
                            + order.getTotalPrice()

                            + "\n | At : "
                            + order.getScheduled()
                            + "\n"
            );
        }
    }
}
