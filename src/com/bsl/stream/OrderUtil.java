package com.bsl.stream;

import java.util.ArrayList;
import java.util.List;

public class OrderUtil {
    /**
     * Returns a list of 10 sample Order instances for demos/tests.
     */
    public static List<Order> orderList() {
        List<Order> list = new ArrayList<>();
        list.add(new Order(1L, "Alice", "NEW", 199.99, "Pune"));
        list.add(new Order(2L, "Bob", "SHIPPED", 49.50, "Mumbai"));
        list.add(new Order(3L, "Charlie", "CANCELLED", 0.00, "Delhi"));
        list.add(new Order(4L, "David", "PROCESSING", 150.00, "Bangalore"));
        list.add(new Order(5L, "Eve", "NEW", 250.00, "Chennai"));
        list.add(new Order(6L, "Frank", "DELIVERED", 75.25, "Pune"));
        list.add(new Order(7L, "Grace", "RETURNED", 30.00, "Hyderabad"));
        list.add(new Order(8L, "Heidi", "SHIPPED", 120.00, "Kolkata"));
        list.add(new Order(9L, "Ivan", "NEW", 5.99, "Ahmedabad"));
        list.add(new Order(10L, "Judy", "PROCESSING", 999.99, "Surat"));
        return list;
    }
}
