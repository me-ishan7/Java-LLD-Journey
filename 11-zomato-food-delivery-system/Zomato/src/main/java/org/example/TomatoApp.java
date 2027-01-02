
package org.example;

import java.time.LocalDateTime;
import java.util.List;

import org.example.factories.*;
import org.example.models.*;
import org.example.managers.OrderManager;
import org.example.managers.RestaurantManager;
import org.example.strategies.PaymentStrategy;
import org.example.services.NotificationService;

public class TomatoApp {

    public TomatoApp() {
        initializeRestaurants();
    }

    // Initialize Restaurants
    public void initializeRestaurants() {

        Restaurant restaurant1 =
                new Restaurant("Bikaner", "Delhi");

        restaurant1.addMenuItem(
                new MenuItems("P1", "Chole Bhature", 120)
        );

        restaurant1.addMenuItem(
                new MenuItems("P2", "Samosa", 15)
        );

        Restaurant restaurant2 =
                new Restaurant("Haldiram", "Kolkata");

        restaurant2.addMenuItem(
                new MenuItems("P1", "Raj Kachori", 80)
        );

        restaurant2.addMenuItem(
                new MenuItems("P2", "Pav Bhaji", 100)
        );

        restaurant2.addMenuItem(
                new MenuItems("P3", "Dhokla", 50)
        );

        Restaurant restaurant3 =
                new Restaurant("Saravana Bhavan", "Chennai");

        restaurant3.addMenuItem(
                new MenuItems("P1", "Masala Dosa", 90)
        );

        restaurant3.addMenuItem(
                new MenuItems("P2", "Idli Vada", 60)
        );

        restaurant3.addMenuItem(
                new MenuItems("P3", "Filter Coffee", 30)
        );

        RestaurantManager restaurantManager =
                RestaurantManager.getInstance();

        restaurantManager.addRestaurant(restaurant1);
        restaurantManager.addRestaurant(restaurant2);
        restaurantManager.addRestaurant(restaurant3);
    }

    // Search Restaurants
    public List<Restaurant> searchRestaurants(String location) {

        return RestaurantManager.getInstance()
                .searchByLocation(location);
    }

    // Select Restaurant
    public void selectRestaurant(
            Users user,
            Restaurant restaurant) {

        Cart cart = user.getCart();

        cart.setRestaurant(restaurant);
    }

    // Add Item To Cart
    public void addToCart(Users user, String itemCode) {

        Restaurant restaurant =
                user.getCart().getRestaurant();

        if (restaurant == null) {

            System.out.println(
                    "Please select a restaurant first."
            );

            return;
        }

        for (MenuItems item : restaurant.getMenuItems()) {

            if (item.getDish_id().equals(itemCode)) {

                user.getCart().addToCart(item);

                return;
            }
        }

        System.out.println("Item not found!");
    }

    // Checkout Now
    public Order checkoutNow(
            Users user,
            String orderType,
            PaymentStrategy paymentStrategy) {

        return checkout(
                user,
                orderType,
                paymentStrategy,
                new NowOrderFactory()
        );
    }

    // Scheduled Checkout
    public Order checkoutScheduled(
            Users user,
            String orderType,
            PaymentStrategy paymentStrategy,
            String scheduleTime) {

        return checkout(
                user,
                orderType,
                paymentStrategy,
                new ScheduledOrderFactory(scheduleTime)
        ); // FIXED: Use provided scheduleTime
    }

    // Common Checkout Logic
    public Order checkout(
            Users user,
            String orderType,
            PaymentStrategy paymentStrategy,
            OrderFactory orderFactory) { // FIXED: Parent type

        if (user.getCart().isCartEmpty()) {
            System.out.println("Your cart is empty.");
            return null;
        }

        Cart userCart = user.getCart();

        Restaurant orderedRestaurant =
                userCart.getRestaurant();

        List<MenuItems> itemsOrdered =
                userCart.getItems();

        Order order = orderFactory.createOrder(
                user,
                userCart,
                orderedRestaurant,
                itemsOrdered,
                paymentStrategy,
                orderType
        );

        org.example.managers.OrderManager.getInstance().addOrder(order);

        return order;
    }

    // Payment
    public void payForOrder(Users user, Order order) {

        if (order == null) {
            System.out.println("Invalid order.");
            return;
        }

        boolean isPaymentSuccess = order.processPayment();

        if (isPaymentSuccess) {

            NotificationService.notify(order);

            user.getCart().clearCart();
        } else {

            System.out.println("Payment failed!");
        }
    }

    // Print Cart
    public void printUserCart(Users user) {

        System.out.println("Items in cart:");

        System.out.println(
                "------------------------------------"
        );

        for (MenuItems item : user.getCart().getItems()) {

            System.out.println(
                    item.getDish_id()
                            + " : " + item.getDish_name()
                            + " : ₹" + item.getDish_price()
            );
        }

        System.out.println(
                "------------------------------------"
        );

        System.out.println(
                "Grand total : ₹"
                        + user.getCart().getTotalCost()
        );
    }
}
