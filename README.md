# SOA - Spring Boot + MySQL + Swagger UI

Bộ khung gồm 4 service chạy độc lập: Authentication (5000), Product (5001), Order (5002), Reporting (5003).
Mỗi service có Maven project, database MySQL riêng và Swagger UI riêng.

## Yêu cầu
- JDK 17
- Maven 3.8+
- MySQL 8+
- Eclipse hoặc IntelliJ IDEA

## Cấu hình MySQL
Mở `application.properties` của từng service và sửa `spring.datasource.password` thành mật khẩu MySQL trên máy.
Tên database được tự tạo khi service khởi động:
- auth_db
- product_db
- order_db
- report_db

## Chạy service
Mở 4 terminal, lần lượt vào từng thư mục và chạy:
```bash
mvn spring-boot:run
```
Thứ tự khuyến nghị: auth-service, product-service, order-service, report-service.

## Swagger UI
- Auth: http://localhost:5000/swagger-ui/index.html
- Product: http://localhost:5001/swagger-ui/index.html
- Order: http://localhost:5002/swagger-ui/index.html
- Report: http://localhost:5003/swagger-ui/index.html

## Luồng kiểm thử
1. Auth Swagger -> POST `/auth/register` tạo tài khoản.
2. Auth Swagger -> POST `/auth/login`, sao chép trường `token`.
3. Mở Swagger của Product, Order, Report -> nhấn Authorize. Nhập `Bearer <token>`.
4. Product -> POST `/products` tạo sản phẩm.
5. Order -> POST `/orders` tạo đơn hàng. Order Service gọi Product Service để kiểm tra tồn kho và trừ tồn kho.
6. Report -> POST `/reports/orders` và `/reports/products` tạo báo cáo, sau đó GET để xem.

## Lưu ý kỹ thuật quan trọng
- Tất cả service phải dùng cùng giá trị `app.jwt.secret` để xác minh JWT do Auth Service phát hành.
- Đây là phiên bản nền tảng để học tập và phát triển. Các thao tác tạo đơn hàng qua hai service chưa có distributed transaction/Saga; cần bổ sung xử lý bù trừ nếu triển khai thực tế.
- BTH5 yêu cầu báo cáo dựa trên dữ liệu Product và Order. Bản khung hiện lưu dữ liệu báo cáo theo request; bước hoàn thiện tiếp theo là tự động tổng hợp dữ liệu từ Order/Product Service và bổ sung báo cáo tồn kho, số lượng bán, chi phí, lợi nhuận.
