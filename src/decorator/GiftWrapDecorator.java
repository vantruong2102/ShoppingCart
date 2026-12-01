package decorator;

public class GiftWrapDecorator extends OrderDecorator {
    private static final double FEE = 20000;

    public GiftWrapDecorator(OrderComponent order) { super(order); }

    @Override
    public double getCost() { return super.getCost() + FEE; }

    @Override
    public String getDescription() { return super.getDescription() + " + Gói quà"; }
}
