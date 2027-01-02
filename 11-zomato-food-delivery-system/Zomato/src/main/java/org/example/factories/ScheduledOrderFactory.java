
package org.example.factories;

import org.example.models.*;
import org.example.strategies.PaymentStrategy;

import java.util.List;

public class ScheduledOrderFactory extends OrderFactory {

    private String scheduleTime;

    public ScheduledOrderFactory(String scheduleTime) {
        this.scheduleTime = scheduleTime;
    }

    @Override
    public Order createOrder(
            Users user,
            Cart cart,
            Restaurant restaurant,
            List<MenuItems> menuItems,
            PaymentStrategy paymentStrategy,
            String orderType
    ) {

        Order order;

        if (orderType.equalsIgnoreCase("Delivery")) {

            DeliveryOrder deliveryOrder = new DeliveryOrder();

            deliveryOrder.setUserAddress(user.getAddress());

            order = deliveryOrder;

        } else {

            PickupOrder pickupOrder = new PickupOrder();

            pickupOrder.setRestaurantAddress(
                    restaurant.getLocation()
            );

            order = pickupOrder;
        }

        order.setUsers(user);
        order.setRestaurant(restaurant);
        order.setMenuItems(menuItems);
        order.setPaymentStrategy(paymentStrategy);

        order.setScheduled(scheduleTime);

        order.setTotalPrice(cart.getTotalCost());

        return order;
    }
}
