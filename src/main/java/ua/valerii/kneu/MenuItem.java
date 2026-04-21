package ua.valerii.kneu;

import java.util.ArrayList;
import java.util.List;

public class MenuItem implements Product {
    private Long id;
    private String name;
    private double price;

    public MenuItem() {
    }

    public MenuItem(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    private List<Order> orders = new ArrayList<>(); // Замовлення, в яких фігурує ця страва

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}