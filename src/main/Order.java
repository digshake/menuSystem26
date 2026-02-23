package main;

import java.util.ArrayList;

public class Order {
    
    private ArrayList<MenuItem> items;

    public Order() {
        items = new ArrayList<>(); //empty
    }

    public int getNumberOfItems() {
        return items.size();
    }

    public void addItem(MenuItem mi) {
        items.add(mi);
    }

    public double computeSubtotal() {
        double sum = 0;
        for(MenuItem mi : items) {
            sum += mi.getPrice();
        }
        return sum;
    }
}
