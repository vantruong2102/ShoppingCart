package composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Combo implements ProductComponent {
    private final String name;
    private final List<ProductComponent> children = new ArrayList<>();

    public Combo(String name) { this.name = Objects.requireNonNull(name); }

    public void add(ProductComponent component) {
        Objects.requireNonNull(component);
        if (component == this || (component instanceof Combo && ((Combo) component).contains(this))) {
            throw new IllegalArgumentException("A combo cannot contain itself directly or indirectly");
        }
        children.add(component);
    }

    private boolean contains(ProductComponent target) {
        for (ProductComponent child : children) {
            if (child == target || (child instanceof Combo && ((Combo) child).contains(target))) {
                return true;
            }
        }
        return false;
    }

    public void remove(ProductComponent component) { children.remove(component); }

    @Override
    public String getName() { return name; }

    @Override
    public double getPrice() {
        double total = 0;
        for (ProductComponent child : children) {
            total += child.getPrice();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.printf(Locale.forLanguageTag("vi-VN"), "%s+ %s: %,.0f đ%n", indent, name, getPrice());
        for (ProductComponent child : children) {
            child.display(indent + "    ");
        }
    }
}
