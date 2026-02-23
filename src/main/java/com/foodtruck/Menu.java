package com.foodtruck;

import java.util.HashMap;

public class Menu {
    private HashMap<String, MenuItem> items;

    public Menu() {
        items = new HashMap<>();

        // Salads (3)
        items.put("salad_greek", new Salad("Greek Salad", 7.50));
        items.put("salad_caesar", new Salad("Caesar Salad", 7.25));
        items.put("salad_garden", new Salad("Garden Salad", 6.75));
        items.put("salad_fruit", new Salad("Fruit Salad", 5.00));
        items.put("salad_potato", new Salad("Potato Salad", 6.75));

        // Sandwiches (3)
        items.put("sandwich_turkey", new Sandwich("Turkey Sandwich", 9.50));
        items.put("sandwich_veggie", new Sandwich("Veggie Sandwich", 8.75));
        items.put("sandwich_tuna", new Sandwich("Tuna Sandwich", 9.25));
        items.put("sandwich_chicken", new Sandwich("Chicken Sandwich", 8.00));
        items.put("sandwich_idiot", new Sandwich("Idiot Sandwich (Gordon Ramsay Once Said)", 11.11));

        // Drinks (3)
        items.put("drink_water", new Drink("Water", 1.50));
        items.put("drink_lemonade", new Drink("Lemonade", 2.75));
        items.put("drink_icedtea", new Drink("Iced Tea", 2.50));
        items.put("cola", new Drink("Cola", 1.50));
        items.put("water_seltzer", new Drink("Seltzer Water", 1.50));
    }

    public MenuItem getItem(String code) {
        return items.get(code);
    }
}
