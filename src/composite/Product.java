package composite;

import java.util.Locale;
import java.util.Objects;

public class Product implements ProductComponent {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = Objects.requireNonNull(name);
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Invalid price");
        }
        this.price = price;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double getPrice() { return price; }

    @Override
    public void display(String indent) {
        System.out.printf(Locale.forLanguageTag("vi-VN"), "%s- %s: %,.0f đ%n", indent, name, price);
    }
}
