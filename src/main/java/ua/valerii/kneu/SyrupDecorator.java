package ua.valerii.kneu;

public class SyrupDecorator extends MenuItemDecorator {
    public SyrupDecorator(Product wrappedItem) {
        super(wrappedItem);
    }

    @Override
    public String getName() {
        return super.getName() + " + Карамельний сироп";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 20.0;
    }
}