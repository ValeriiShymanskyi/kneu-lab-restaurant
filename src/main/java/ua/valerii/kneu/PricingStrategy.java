package ua.valerii.kneu;

public interface PricingStrategy {
    double calculateFinalPrice(double rawTotal);
}