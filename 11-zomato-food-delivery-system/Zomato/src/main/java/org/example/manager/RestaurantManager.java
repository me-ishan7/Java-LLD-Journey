
package org.example.managers;

import org.example.models.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantManager {

    private List<Restaurant> restaurantList;

    private static RestaurantManager instance;

    private RestaurantManager() {
        restaurantList = new ArrayList<>(); // FIXED
    }

    // Singleton Pattern
    public static RestaurantManager getInstance() {

        if (instance == null) {
            instance = new RestaurantManager(); // FIXED
        }

        return instance;
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurantList.add(restaurant);
    }

    public List<Restaurant> searchByLocation(String location) {

        List<Restaurant> result = new ArrayList<>();

        for (Restaurant restaurant : restaurantList) {

            if (restaurant.getLocation()
                    .equalsIgnoreCase(location)) {

                result.add(restaurant);
            }
        }

        return result;
    }
}
