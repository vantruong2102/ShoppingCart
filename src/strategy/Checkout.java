package strategy;

import java.util.Objects;

public class Checkout {
    private DiscountStrategy strategy = new NoDiscount();

    public void setStrategy(DiscountStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public double calculateDiscount(double totalAmount) {
        if (!Double.isFinite(totalAmount) || totalAmount < 0) {
            throw new IllegalArgumentException("Invalid total amount");
        }
        return Math.max(0, Math.min(totalAmount, strategy.calculateDiscount(totalAmount)));
    }

    public double calculateFinalAmount(double totalAmount) {
        return totalAmount - calculateDiscount(totalAmount);
    }
}
