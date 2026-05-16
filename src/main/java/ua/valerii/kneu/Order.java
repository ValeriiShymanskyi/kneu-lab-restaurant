package ua.valerii.kneu;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Order {
    private Long id;
    private Date orderTime;
    private Customer customer;
    private Administrator administrator; // Адміністратор, який підтвердив замовлення

    private Set<Product> menuItems = new HashSet<>(); // Страви в замовленні

    private PricingStrategy pricingStrategy = new RegularPricingStrategy();

    public Order() {
    }

    public Order(Long id, Date orderTime) {
        this.id = id;
        this.orderTime = orderTime;
    }

    public Set<Product> getMenuItems() {
        return menuItems;
    }

    public void setMenuItems(Set<Product> menuItems) {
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

    public Date getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(Date orderTime) {
        this.orderTime = orderTime;
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double getTotalAmount() {
        double rawTotal = 0.0;
        for (Product item : menuItems) {
            rawTotal += item.getPrice();
        }

        return pricingStrategy.calculateFinalPrice(rawTotal);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", orderTime=" + orderTime +
                '}';
    }
}