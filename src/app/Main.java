package app;

import composite.Combo;
import composite.Product;
import iterator.CartIterator;
import iterator.ShoppingCart;
import decorator.BaseOrder;
import decorator.OrderComponent;
import decorator.GiftWrapDecorator;
import decorator.ExpressDeliveryDecorator;
import strategy.Checkout;
import strategy.PercentageDiscount;
import strategy.FixedDiscount;
import java.util.Locale;

public class Main {
    private static final Locale VI = Locale.forLanguageTag("vi-VN");

    public static void main(String[] args) {
        // 1. Composite: tạo sản phẩm và combo.
        Product book = new Product("Sách Design Patterns", 300000);
        Product pen = new Product("Bút ký", 50000);
        Combo studentCombo = new Combo("Combo Sinh Viên");
        studentCombo.add(new Product("Tai nghe", 400000));
        studentCombo.add(new Product("Chuột", 200000));

        // 2. Iterator: duyệt giỏ hàng mà không truy cập List bên trong.
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(book);
        cart.addItem(pen);
        cart.addItem(studentCombo);
        System.out.println("===== CHI TIẾT GIỎ HÀNG =====");
        CartIterator iterator = cart.getIterator();
        while (iterator.hasNext()) {
            iterator.next().display("");
        }
        printMoney("Tổng tiền gốc", cart.getTotal());

        // 3. Decorator: cộng dồn dịch vụ tùy chọn.
        OrderComponent order = new BaseOrder(cart.getTotal());
        order = new GiftWrapDecorator(order);
        order = new ExpressDeliveryDecorator(order);
        double totalAmount = order.getCost();
        System.out.println("\n===== DỊCH VỤ BỔ SUNG =====");
        System.out.println(order.getDescription());
        printMoney("Tổng sau dịch vụ", totalAmount);

        // 4. Strategy: thay đổi chính sách giảm giá tại runtime.
        Checkout checkout = new Checkout();
        System.out.println("\n===== THANH TOÁN =====");
        checkout.setStrategy(new PercentageDiscount(10));
        printMoney("Giảm giá 10%", checkout.calculateDiscount(totalAmount));
        printMoney("Thanh toán lần 1", checkout.calculateFinalAmount(totalAmount));

        // Giả định giữ ngưỡng 500.000đ theo ví dụ trong đề.
        checkout.setStrategy(new FixedDiscount(150000, 500000));
        printMoney("Giảm trực tiếp", checkout.calculateDiscount(totalAmount));
        printMoney("Thanh toán lần 2", checkout.calculateFinalAmount(totalAmount));
    }

    private static void printMoney(String label, double amount) {
        System.out.printf(VI, "%s: %,.0f đ%n", label, amount);
    }
}
