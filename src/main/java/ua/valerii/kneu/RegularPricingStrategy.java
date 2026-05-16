package ua.valerii.kneu;

public class RegularPricingStrategy implements PricingStrategy {
    @Override
    public double calculateFinalPrice(double rawTotal) {
        return rawTotal;
    }
}