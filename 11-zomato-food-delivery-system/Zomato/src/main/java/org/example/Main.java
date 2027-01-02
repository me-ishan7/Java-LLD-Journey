
package org.example;

import org.example.models.*;
import org.example.strategies.*;

public class Main {

    public static void main(String[] args) {

        TomatoApp app = new TomatoApp();

        // Create User
        Users user = new Users(
                1,
                "Ishan",
                "Greater Noida"
        );

        // Search Restaurant
        System.out.println("Searching Restaurants...");

        for (Restaurant restaurant :
                app.searchRestaurants("Delhi")) {

            System.out.println(
                    restaurant.getName()
                            + " - " + restaurant.getLocation()
            );
        }

        // Select Restaurant
        Restaurant restaurant =
                app.searchRestaurants("Delhi").get(0);

        app.selectRestaurant(user, restaurant);

        // Add Items
        app.addToCart(user, "P1");
        app.addToCart(user, "P2");

        // Print Cart
        app.printUserCart(user);

        // Select Payment Strategy
        PaymentStrategy payment =
                new UpiPaymentStrategy("9876543210");

        // Checkout
        Order order = app.checkoutNow(
                user,
                "Delivery",
                payment
        );

        // Payment
        app.payForOrder(user, order);
    }
}
