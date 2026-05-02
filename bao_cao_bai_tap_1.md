# Báo cáo bài tập 1

## 1. Giải thích lỗi
*   **Lọt khoảng trắng vào Database:** Do sử dụng annotation `@NotNull`. Annotation này chỉ chặn được giá trị `null`, nhưng không chặn được chuỗi chỉ chứa dấu khoảng trắng. 
*   **Lỗi 500 khi dùng Postman:** Do thiếu annotation `@Valid` ở tham số trong Controller. Điều này khiến hệ thống bỏ qua toàn bộ việc lọc dữ liệu rác, dẫn đến xung đột khi lưu vào Database và làm sập hệ thống (gây ra lỗi 500).

## 2. Giải pháp khắc phục
1. Thay đổi `@NotNull` thành `@NotBlank` trong file DTO để chặn triệt để cả trường hợp người dùng cố tình nhập toàn khoảng trắng.
2. Thêm `@Valid` vào trước đối tượng DTO và bổ sung thêm `BindingResult` vào trong hàm của Controller. Việc này giúp chúng ta chủ động bắt lỗi dữ liệu đầu vào và trả về thông báo lỗi 400 (Bad Request) cho người dùng thay vì để ứng dụng bị lỗi 500.
