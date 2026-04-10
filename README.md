# 🎓 TutorFinder - Hệ Thống Quản Lý Gia Sư (Backend Console)

Dự án được xây dựng trong khuôn khổ môn học hướng đối tượng (OOP) bằng ngôn ngữ Java. Hệ thống cho phép kết nối giữa Học viên và Gia sư, hỗ trợ quản lý hồ sơ, đặt lịch học và thanh toán giả lập.

## 🚀 Tính năng chính (Use Cases)

Dự án hoàn thiện 10 Use Case trọng tâm:
1.  **Đăng ký/Đăng nhập**: Quản lý tài khoản Student & Tutor.
2.  **Tìm kiếm Gia sư (UC03)**: Tìm kiếm theo môn học và xem danh sách.
3.  **Đặt lịch học (UC05)**: Kết nối học viên với gia sư mong muốn.
4.  **Thanh toán (UC06)**: Hệ thống ví điện tử giả lập, trừ tiền khi thanh toán học phí.
5.  **Đánh giá (UC07)**: Hệ thống Rating tính điểm trung bình sao cho gia sư.
6.  **Cập nhật hồ sơ (UC08)**: Gia sư tự cập nhật học phí.
7.  **Duyệt hồ sơ (UC09)**: Admin kiểm duyệt gia sư trước khi hiển thị công khai.
8.  **Quản lý người dùng (UC10)**: Admin có quyền xóa tài khoản.

## 🏗️ Cấu trúc dự án (Architecture)

Dự án được tổ chức theo mô hình **Model-Service** để đảm bảo tính đóng gói (Encapsulation) và dễ mở rộng:

* **`com.tutorfinder.model`**: Chứa các thực thể dữ liệu (`User`, `Student`, `Tutor`, `Booking`).
* **`com.tutorfinder.service`**: Chứa logic xử lý nghiệp vụ (`TutorManager`, `BookingManager`).
* **`com.tutorfinder.Main`**: Giao diện Menu tương tác qua Console.

## 🛠️ Công nghệ sử dụng
* **Ngôn ngữ**: Java JDK 25+
* **Quản lý mã nguồn**: Git & GitHub
* **IDE**: IntelliJ IDEA

## 📝 Hướng dẫn chạy chương trình
1. Clone dự án: `git clone <link-github-cua-ban>`
2. Mở dự án trong IntelliJ IDEA.
3. Chạy file `src/main/java/com/tutorfinder/Main.java`.
4. Sử dụng các phím số từ 0-9 trên bàn phím để tương tác với Menu.

## 👤 Tác giả
* **Vũ Minh Hiếu** - Sinh viên ngành Mạng và Dịch vụ Internet.
* **Vai trò**: Full-stack Developer (Nhóm 1 người).