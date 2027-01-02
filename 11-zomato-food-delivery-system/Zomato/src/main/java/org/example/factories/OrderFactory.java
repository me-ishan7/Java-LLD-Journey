
package org.example.factories;

import org.example.models.*;
import org.example.strategies.PaymentStrategy;

import java.util.List;

public abstract class OrderFactory {

    public abstract Order createOrder(
            Users user,
            Cart cart,
            Restaurant restaurant,
            List<MenuItems> menuItems,
            PaymentStrategy paymentStrategy,
            String orderType
    );
}
