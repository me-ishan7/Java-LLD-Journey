
package org.example.factories;

import org.example.models.*;
import org.example.strategies.PaymentStrategy;

import java.time.LocalDateTime;
import java.util.List;

public class NowOrderFactory extends OrderFactory {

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

        // FIXED: Correct current date and time
        order.setScheduled(
                String.valueOf(LocalDateTime.now())
        );

        order.setTotalPrice(cart.getTotalCost());

        return order;
    }
}
