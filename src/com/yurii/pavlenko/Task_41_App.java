package com.yurii.pavlenko;

/**
 * Task_41_App: Online Store Order Tracking.
 * Demonstrates the use of the ternary operator to categorize
 * order numbers as "Even" or "Odd" for logistics processing.
 */
public class Task_41_App {
    public static void main(String[] args) {
        // Assign any integer to represent the order identification number
        int orderNumber = 42;

        // Use the ternary operator to determine parity
        // Logic: if orderNumber divided by 2 has no remainder, it's Even.
        String orderStatus = (orderNumber % 2 == 0) ? "Even" : "Odd";

        // Output the resulting status to the console
        System.out.println("Order number " + orderNumber + " is: " + orderStatus);
    }
}