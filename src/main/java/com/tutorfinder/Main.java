package com.tutorfinder;

import com.tutorfinder.model.Student;
import com.tutorfinder.model.Tutor;
import com.tutorfinder.service.TutorManager;
import com.tutorfinder.service.BookingManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TutorManager manager = new TutorManager();
        BookingManager bookingManager = new BookingManager(); // Khởi tạo Manager đặt lịch
        Scanner sc = new Scanner(System.in);
        int choice;

        // Dữ liệu mẫu
        manager.addTutor(new Tutor("T01", "Thay Ba", "ba@gmail.com", "123", "Toán", 150000));
        manager.addTutor(new Tutor("T02", "Co Thao", "thao@gmail.com", "123", "Anh", 200000));
        // Tạo 1 học viên mẫu có sẵn 500k trong tài khoản
        Student studentMau = new Student("S01", "Hieu Vu", "hieu@gmail.com", "123", 12);
        studentMau.updateBalance(500000); // Nạp 500k để đi thuê gia sư
        do {
            System.out.println("\n===== HỆ THỐNG TUTORFINDER =====");
            System.out.println("1. Xem danh sách Gia sư (UC03)");
            System.out.println("2. Tìm kiếm Gia sư (UC03)");
            System.out.println("3. Cập nhật học phí (UC08)");
            System.out.println("4. Xóa gia sư (UC10)");
            System.out.println("5. Gửi yêu cầu thuê gia sư (UC05)");
            System.out.println("6. Xem danh sách đặt lịch (Admin)");
            System.out.println("7. Duyệt hồ sơ gia sư (UC09)");
            System.out.println("8. Thanh toán học phí (UC06)");
            System.out.println("9. Đánh giá gia sư (UC07)");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            choice = sc.nextInt();
            sc.nextLine(); // Chống trôi lệnh

            switch (choice) {
                case 1: manager.showAllTutors(); break;
                case 2:
                    System.out.print("Nhập môn học: ");
                    manager.searchBySubject(sc.nextLine());
                    break;
                case 3:
                    System.out.print("ID gia sư: "); String idU = sc.nextLine();
                    System.out.print("Giá mới: "); double gia = sc.nextDouble();
                    manager.updateHourlyRate(idU, gia);
                    break;
                case 4:
                    System.out.print("ID cần xóa: ");
                    manager.deleteTutor(sc.nextLine());
                    break;
                case 5:
                    System.out.print("ID của bạn: "); String sId = sc.nextLine();
                    System.out.print("ID gia sư muốn thuê: "); String tId = sc.nextLine();
                    bookingManager.createBooking(sId, tId);
                    break;
                case 6: bookingManager.showAllBookings(); break;
                case 7:
                    System.out.print("ID gia sư cần duyệt: ");
                    manager.approveTutor(sc.nextLine());
                    break;
                case 8:
                    System.out.println("--- THANH TOÁN ---");
                    System.out.print("Nhập số tiền cần thanh toán: ");
                    double money = sc.nextDouble();
                    // Giả sử studentMau đang thực hiện thanh toán
                    if (studentMau.updateBalance(-money)) {
                        System.out.println("Thanh toán thành công! Số dư còn lại: " + studentMau.getBalance() + "đ");
                    }
                    break;
                case 9:
                    System.out.println("--- ĐÁNH GIÁ ---");
                    System.out.print("Nhập ID gia sư muốn đánh giá: ");
                    String idRate = sc.nextLine();
                    System.out.print("Nhập số sao (1-5): ");
                    double stars = sc.nextDouble();
                    manager.rateTutor(idRate, stars);
                    break;
                case 0: System.out.println("Tạm biệt!"); break;
                default: System.out.println("không hợp lệ!");
            }
        } while (choice != 0);
    }
}