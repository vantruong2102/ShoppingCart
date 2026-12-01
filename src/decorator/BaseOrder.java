package decorator;

public class BaseOrder implements OrderComponent {
    private final double originalPrice;

    public BaseOrder(double originalPrice) {
        if (!Double.isFinite(originalPrice) || originalPrice < 0) {
            throw new IllegalArgumentException("Invalid order price");
        }
        this.originalPrice = originalPrice;
    }

    @Override
    public double getCost() { return originalPrice; }

    @Override
    public String getDescription() { return "Đơn hàng gốc"; }
}
