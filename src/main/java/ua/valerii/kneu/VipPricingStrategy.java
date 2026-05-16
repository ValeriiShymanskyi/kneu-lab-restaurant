package ua.valerii.kneu;

public class VipPricingStrategy implements PricingStrategy {
    @Override
    public double calculateFinalPrice(double rawTotal) {
        return rawTotal * 0.75;
    }
}