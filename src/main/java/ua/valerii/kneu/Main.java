package ua.valerii.kneu;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Створення страв меню
        MenuItem pizza = new MenuItem(1L, "Піца Маргарита", 250.0);
        MenuItem salad = new MenuItem(2L, "Салат Цезар", 180.0);
        MenuItem coffee = new MenuItem(3L, "Кава Еспресо", 50.0);

        // Створення адміністратора
        Administrator admin = new Administrator(1L, "Олена", "Коваленко", "Менеджер залу");

        // Створення клієнта
        Customer customer = new Customer(1L, "Олексій", "Петренко", "alex@gmail.com", "+380501234567");

        // Створення замовлення (загальна сума замовлення 250 + 180 + 50 = 480)
        Order order = new Order(1L, 480.0, new Date());

        // Додавання клієнта та адміністратора до замовлення
        order.setCustomer(customer);
        order.setAdministrator(admin);

        // Додавання страв до замовлення
        order.getMenuItems().add(pizza);
        order.getMenuItems().add(salad);
        order.getMenuItems().add(coffee);

        // Додавання замовлення у список замовлень клієнта
        customer.getOrders().add(order);

        // Додавання замовлення у список замовлень якими керує адміністратор
        admin.getOrders().add(order);

        // Вивід інформації
        System.out.println("\n--- Деталі замовлення №" + order.getId() + " ---");
        System.out.println("Клієнт: " + customer.getFirstName() + " " + customer.getLastName());
        System.out.println("Обробляє адміністратор: " + order.getAdministrator().getFirstName() + " "
                + order.getAdministrator().getLastName() + " (" + order.getAdministrator().getPosition() + ")");

        System.out.println("\nСписок страв:");
        for (MenuItem item : order.getMenuItems()) {
            System.out.println("- " + item.getName() + " (Ціна: " + item.getPrice() + " грн)");
        }

        System.out.println("\nРахунок до оплати: " + order.getTotalAmount() + " грн");
    }
}