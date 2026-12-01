package iterator;

import composite.ProductComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ShoppingCart {
    private final List<ProductComponent> items = new ArrayList<>();

    public void addItem(ProductComponent item) {
        items.add(Objects.requireNonNull(item));
    }

    public double getTotal() {
        double total = 0;
        for (ProductComponent item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public CartIterator getIterator() {
        return new ConcreteCartIterator(items);
    }
}
