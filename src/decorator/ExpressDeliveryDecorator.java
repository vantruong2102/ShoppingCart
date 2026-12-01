package decorator;

public class ExpressDeliveryDecorator extends OrderDecorator {
    private static final double FEE = 30000;

    public ExpressDeliveryDecorator(OrderComponent order) { super(order); }

    @Override
    public double getCost() { return super.getCost() + FEE; }

    @Override
    public String getDescription() { return super.getDescription() + " + Giao hỏa tốc"; }
}
