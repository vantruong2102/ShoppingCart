package iterator;

import composite.ProductComponent;

public interface CartIterator {
    boolean hasNext();
    ProductComponent next();
}
