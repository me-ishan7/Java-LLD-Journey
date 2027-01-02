
package org.example.services;

import org.example.models.Order;
import org.example.models.MenuItems;

import java.util.List;

public class NotificationService {

    public static void notify(Order order) {

        System.out.println(
                "\nNotification: New "
                        + order.getType()
                        + " order placed!"
        );

        System.out.println("--------------------------------");

        System.out.println(
                "Order ID: " + order.getOrderId()
        );

        System.out.println(
                "Customer: " + order.getUsers().getName()
        );

        System.out.println(
                "Restaurant: "
                        + order.getRestaurant().getName()
        );

        System.out.println("Items Ordered:");

        List<MenuItems> items = order.getMenuItems();

        for (MenuItems item : items) {

            System.out.println(
                    " - " + item.getDish_name()
                            + " (₹" + item.getDish_price() + ")"
            );
        }

        System.out.println(
                "Total: ₹" + order.getTotalPrice()
        );

        System.out.println(
                "Scheduled For: " + order.getScheduled()
        );

        System.out.println("Payment: Done");

        System.out.println("--------------------------------");
    }
}
