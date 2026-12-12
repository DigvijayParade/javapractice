package stream_api;

import java.util.*;
import java.util.stream.Collectors;

public class CustomerOrder {
    private int orderId;
    private String customer;
    private String status; // "DELIVERED", "PENDING", "CANCELLED"
    private double amount;

    public CustomerOrder(int orderId, String customer, String status, double amount) {
        this.orderId = orderId;
        this.customer = customer;
        this.status = status;
        this.amount = amount;
    }

    public int getOrderId() { return orderId; }
    public String getCustomer() { return customer; }
    public String getStatus() { return status; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return "#" + orderId + " " + customer + " [" + status + " - ₹" + amount + "]";
    }
}