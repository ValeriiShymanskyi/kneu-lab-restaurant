package ua.valerii.kneu;

public class SaleDayPricingStrategy implements PricingStrategy {
    @Override
    public double calculateFinalPrice(double rawTotal) {
        return rawTotal * 0.85;
    }
}
