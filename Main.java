/*
 Technical Event Management System
 Console based Java application
*/

import java.util.*;

public class Main {

    static ArrayList<String> items = new ArrayList<>();
    static ArrayList<String> cart = new ArrayList<>();

    public static void main(String[] args) {

        // Admin adds items
        System.out.println("Admin Login Successful");
        items.add("Laptop");
        items.add("Projector");
        System.out.println("Items added by Admin");

        // User flow
        System.out.println("User Login Successful");
        System.out.println("Available Items: " + items);

        cart.add(items.get(0));
        System.out.println("Item added to cart");

        System.out.println("Order Placed Successfully");
    }
}
