package decorator;

public class InsuranceDecorator extends OrderDecorator {
    private static final double FEE = 50000;

    public InsuranceDecorator(OrderComponent order) { super(order); }

    @Override
    public double getCost() { return super.getCost() + FEE; }

    @Override
    public String getDescription() { return super.getDescription() + " + Bảo hiểm rơi vỡ"; }
}
