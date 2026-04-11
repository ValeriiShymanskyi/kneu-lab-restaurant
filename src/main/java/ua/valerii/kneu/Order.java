package ua.valerii.kneu;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Order {
    private Long id;
    private double totalAmount; // Рахунок до оплати
    private Date orderTime;
    private Customer customer;
    private Administrator administrator; // Адміністратор, який підтвердив замовлення

    private Set<MenuItem> menuItems = new HashSet<>(); // Страви в замовленні

    public Order() {
    }

    public Order(Long id, double totalAmount, Date orderTime) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.orderTime = orderTime;
    }

    public Set<MenuItem> getMenuItems() {
        return menuItems;
    }

    public void setMenuItems(Set<MenuItem> menuItems) {
        this.menuItems = menuItems;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Date getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(Date orderTime) {
        this.orderTime = orderTime;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", totalAmount=" + totalAmount +
                ", orderTime=" + orderTime +
                '}';
    }
}