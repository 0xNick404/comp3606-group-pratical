package com.example.furnitureorderingapp;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Represents a single order receipt. This object will be saved directly to a file.
 * It MUST implement Serializable to be written with ObjectOutputStream.
 */
public class Receipt implements Serializable {
    // A version ID is recommended for Serializable classes to handle future updates.
    private static final long serialVersionUID = 1L;

    private String customerName;
    private String shippingDate;
    private int totalCost;
    private ArrayList<String> items;

    // Constructor to create a new receipt
    public Receipt(String customerName, String shippingDate, int totalCost, ArrayList<String> items) {
        this.customerName = customerName;
        this.shippingDate = shippingDate;
        this.totalCost = totalCost;
        this.items = items;
    }

    // --- Getters for displaying data ---
    public String getCustomerName() {
        return customerName;
    }

    public String getShippingDate() {
        return shippingDate;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public ArrayList<String> getItems() {
        return items;
    }

    // --- Method to update the object ---
    public void updateOrder(ArrayList<String> newItems, int newTotalCost) {
        this.items = newItems; // Replace the old list with the new, full list
        this.totalCost = newTotalCost;
    }

    // A toString() method is useful for converting the object to a displayable format
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Customer: ").append(customerName).append("\n");
        sb.append("Shipping Date: ").append(shippingDate).append("\n");
        sb.append("Total Cost: $").append(totalCost).append("\n\n");
        sb.append("--- Items Purchased ---\n");
        if (items != null) {
            for (String item : items) {
                sb.append("- ").append(item).append("\n");
            }
        }
        return sb.toString();
    }
}
