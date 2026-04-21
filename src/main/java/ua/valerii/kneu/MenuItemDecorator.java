package ua.valerii.kneu;

public abstract class MenuItemDecorator implements Product {
    Product wrappedItem;

    public MenuItemDecorator(Product wrappedItem) {
        this.wrappedItem = wrappedItem;
    }

    @Override
    public String getName() {
        return wrappedItem.getName();
    }

    @Override
    public double getPrice() {
        return wrappedItem.getPrice();
    }
}