# ShoppingCartSystem

Java thuần (JDK 8 trở lên), không cần thư viện ngoài.

## Chạy trong Eclipse
Tạo Java Project tên ShoppingCartSystem, chép các package trong src vào src của project, mở app/Main.java và Run As > Java Application. Có thể dùng IntelliJ hoặc VS Code tương tự (đánh dấu src là Sources Root).

## Chạy bằng PowerShell tại thư mục project
```powershell
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $files
java -cp out app.Main
```

## Thiết kế
- Composite: ProductComponent, Product, Combo (hỗ trợ lồng nhau).
- Iterator: ShoppingCart, CartIterator, ConcreteCartIterator (duyệt bản sao danh sách tại thời điểm tạo iterator).
- Decorator: OrderComponent, BaseOrder, OrderDecorator, GiftWrapDecorator, InsuranceDecorator, ExpressDeliveryDecorator.
- Strategy: Checkout, DiscountStrategy, NoDiscount, PercentageDiscount, FixedDiscount, VIPDiscount.

Giữ double theo UML; hệ thống thực tế nên dùng BigDecimal hoặc số nguyên đơn vị đồng. VIPDiscount nhận tỷ lệ cấu hình và chỉ được chọn khi khách đủ điều kiện VIP; không giả định một tỷ lệ VIP cụ thể. FixedDiscount trong Main dùng ngưỡng 500.000đ theo ví dụ đề bài. Giảm giá tính trên tổng sau dịch vụ và hai chiến lược thay thế nhau, không cộng dồn.

## Câu hỏi tư duy
Không cần sửa ShoppingCart khi thêm VIPDiscount hoặc ExtendedWarrantyDecorator. Chỉ cần triển khai DiscountStrategy hoặc kế thừa OrderDecorator, sau đó lựa chọn ở tầng gọi (Main hoặc giao diện). Đây là Open/Closed Principle.
