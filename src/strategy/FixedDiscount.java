package strategy;

public class FixedDiscount implements DiscountStrategy {
    private final double discountAmount;
    private final double minimumOrderAmount;

    public FixedDiscount(double discountAmount, double minimumOrderAmount) {
        if (!Double.isFinite(discountAmount) || !Double.isFinite(minimumOrderAmount)
                || discountAmount < 0 || minimumOrderAmount < 0) {
            throw new IllegalArgumentException("Invalid discount settings");
        }
        this.discountAmount = discountAmount;
        this.minimumOrderAmount = minimumOrderAmount;
    }

    @Override
    public double calculateDiscount(double totalAmount) {
        return totalAmount >= minimumOrderAmount ? Math.min(discountAmount, totalAmount) : 0;
    }
}
