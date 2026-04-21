package ua.valerii.kneu;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Формування замовлень з Декоратором ---");

        // звичайна піца
        Product normalPizza = new MenuItem(1L, "Піца Маргарита", 250.0);
        // піца з подвійним сиром
        Product cheesePizza = new ExtraCheeseDecorator(new MenuItem(2L, "Піца Маргарита", 250.0));
        // кава з сиропом
        Product syrupCoffee = new SyrupDecorator(new MenuItem(3L, "Кава Еспресо", 50.0));
        // дивна піца з подвійним сиром і сиропом
        Product syrupCheesePizza = new SyrupDecorator(new ExtraCheeseDecorator(new MenuItem(4L, "Піца Маргарита", 250.0)));

        System.out.println("Страва 1: " + normalPizza.getName());
        System.out.println("Вартість: " + normalPizza.getPrice() + " грн\n");

        System.out.println("Страва 2: " + cheesePizza.getName());
        System.out.println("Вартість: " + cheesePizza.getPrice() + " грн\n");

        System.out.println("Страва 3: " + syrupCoffee.getName());
        System.out.println("Вартість: " + syrupCoffee.getPrice() + " грн\n");

        System.out.println("Страва 4: " + syrupCheesePizza.getName());
        System.out.println("Вартість: " + syrupCheesePizza.getPrice() + " грн\n");
    }
}