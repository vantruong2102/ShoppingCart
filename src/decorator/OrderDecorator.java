package decorator;

import java.util.Objects;

public abstract class OrderDecorator implements OrderComponent {
    protected final OrderComponent wrappedOrder;

    protected OrderDecorator(OrderComponent order) {
        this.wrappedOrder = Objects.requireNonNull(order);
    }

    @Override
    public double getCost() { return wrappedOrder.getCost(); }

    @Override
    public String getDescription() { return wrappedOrder.getDescription(); }
}
