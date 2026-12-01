package iterator;

import composite.ProductComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ConcreteCartIterator implements CartIterator {
    private final List<ProductComponent> items;
    private int position = 0;

    public ConcreteCartIterator(List<ProductComponent> items) {
        this.items = new ArrayList<>(items);
    }

    @Override
    public boolean hasNext() { return position < items.size(); }

    @Override
    public ProductComponent next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more cart items");
        }
        return items.get(position++);
    }
}
