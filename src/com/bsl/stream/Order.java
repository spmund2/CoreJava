package com.bsl.stream;

import java.util.Objects;

public class Order {
    private long id;
    private String customerName;
    private String status;
    private double amount;
    private String city;

    public Order() {
    }

    public Order(long id, String customerName, String status, double amount, String city) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.amount = amount;
        this.city = city;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", status='" + status + '\'' +
                ", amount=" + amount +
                ", city='" + city + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return id == order.id && Double.compare(order.amount, amount) == 0 && Objects.equals(customerName, order.customerName) && Objects.equals(status, order.status) && Objects.equals(city, order.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerName, status, amount, city);
    }
}

