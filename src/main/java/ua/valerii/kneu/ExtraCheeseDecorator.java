package ua.valerii.kneu;

public class ExtraCheeseDecorator extends MenuItemDecorator {
    public ExtraCheeseDecorator(Product wrappedItem) {
        super(wrappedItem);
    }

    @Override
    public String getName() {
        return super.getName() + " + Подвійний сир";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 45.0;
    }
}