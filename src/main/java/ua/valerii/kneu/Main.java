package ua.valerii.kneu;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // звичайна піца
        Product normalPizza = new MenuItem(1L, "Піца Маргарита", 250.0);
        // піца з подвійним сиром
        Product cheesePizza = new ExtraCheeseDecorator(new MenuItem(2L, "Піца Маргарита", 250.0));
        // кава з сиропом
        Product syrupCoffee = new SyrupDecorator(new MenuItem(3L, "Кава Еспресо", 50.0));
        // дивна піца з подвійним сиром і сиропом
        Product syrupCheesePizza = new SyrupDecorator(new ExtraCheeseDecorator(new MenuItem(4L, "Піца Маргарита", 250.0)));

        // Створення адміністратора
        Administrator admin = new Administrator(1L, "Олена", "Коваленко", "Менеджер залу");

        // Створення клієнта
        Customer customer = new Customer(1L, "Олексій", "Петренко", "alex@gmail.com", "+380501234567");

        // Створення замовлення
        Order order = new Order(1L, new Date());

        // Додавання клієнта та адміністратора до замовлення
        order.setCustomer(customer);
        order.setAdministrator(admin);

        // Додавання страв до замовлення
        order.getMenuItems().add(normalPizza);
        order.getMenuItems().add(cheesePizza);
        order.getMenuItems().add(syrupCoffee);
        order.getMenuItems().add(syrupCheesePizza);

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
        for (Product item : order.getMenuItems()) {
            System.out.println("- " + item.getName() + " (Ціна: " + item.getPrice() + " грн)");
        }

        System.out.println("\nРахунок до оплати (без знижки): " + order.getTotalAmount() + " грн");

        // встановлення strategy
        order.setPricingStrategy(new SaleDayPricingStrategy());
        System.out.println("Рахунок до оплати (знижка: 'День знижок'): " + order.getTotalAmount() + " грн");

        System.out.println("\nРахунок створено: " + order.getOrderTime());
    }
}