
package org.example.models;

public class MenuItems {

    private String dish_id;
    private String dish_name;
    private double dish_price;

    public MenuItems(String dish_id, String dish_name,
                     double dish_price) {

        this.dish_id = dish_id;
        this.dish_name = dish_name;
        this.dish_price = dish_price;
    }

    public String getDish_id() {
        return dish_id;
    }

    public void setDish_id(String dish_id) {
        this.dish_id = dish_id; // FIXED
    }

    public String getDish_name() {
        return dish_name;
    }

    public void setDish_name(String dish_name) {
        this.dish_name = dish_name; // FIXED
    }

    public double getDish_price() {
        return dish_price;
    }

    public void setDish_price(double dish_price) {
        this.dish_price = dish_price; // FIXED
    }
}
