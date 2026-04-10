package com.tutorfinder;

import com.tutorfinder.model.User;
import com.tutorfinder.service.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TutorManager manager = new TutorManager();
        BookingManager bookingManager = new BookingManager();
        AuthService auth = new AuthService(manager);
        Scanner sc = new Scanner(System.in);

        // Khởi tạo dữ liệu mẫu để test
        auth.registerTutor("T01", "Thay Ba", "ba@gmail.com", "123", "Toán", 150000, manager);
        auth.registerTutor("T02", "co Thao", "thao@gmail.com", "123", "Toán", 200000, manager);
        auth.registerStudent("S01", "Hieu Vu", "hieu@gmail.com", "123");

        while (true) {
            System.out.println("\n======================================");
            System.out.println("   HỆ THỐNG GIA SƯ TUTORFINDER 2.0");
            System.out.println("======================================");
            System.out.println("1. Đăng nhập");
            System.out.println("2. Đăng ký Học viên");
            System.out.println("3. Đăng ký Gia sư");
            System.out.println("0. Thoát");
            System.out.print("👉 Chọn chức năng: ");

            String cmd = sc.nextLine();
            if (cmd.equals("0")) break;

            switch (cmd) {
                case "1":
                    System.out.print("📧 Email: "); String e = sc.nextLine();
                    System.out.print("🔑 Pass: "); String p = sc.nextLine();
                    if (auth.login(e, p)) {
                        runMenu(sc, manager, bookingManager, auth);
                    }
                    break;
                case "2":
                    System.out.print("👤 Tên học viên: "); String n = sc.nextLine();
                    System.out.print("📧 Email đăng ký: "); String em = sc.nextLine();
                    System.out.print("🔑 Mật khẩu: "); String pa = sc.nextLine();
                    auth.registerStudent("S" + System.currentTimeMillis() % 1000, n, em, pa);
                    break;
                case "3":
                    System.out.print("👤 Tên gia sư: "); String tn = sc.nextLine();
                    System.out.print("📚 Môn dạy: "); String sub = sc.nextLine();
                    System.out.print("💰 Học phí/h: ");
                    double rate = Double.parseDouble(sc.nextLine());
                    System.out.print("📧 Email đăng ký: "); String tem = sc.nextLine();
                    System.out.print("🔑 Mật khẩu: "); String tpa = sc.nextLine();
                    auth.registerTutor("T" + System.currentTimeMillis() % 1000, tn, tem, tpa, sub, rate, manager);
                    break;
                default:
                    System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
        System.out.println("👋 Cảm ơn bạn đã sử dụng hệ thống!");
    }

    public static void runMenu(Scanner sc, TutorManager tm, BookingManager bm, AuthService auth) {
        User user = auth.getCurrentUser();
        String role = user.getRole();

        while (true) {
            System.out.println("\n--- 👤 [" + role + "] " + user.getFullName().toUpperCase() + " ---");
            System.out.println("1. Xem danh sách Gia sư");
            System.out.println("2. Tìm kiếm Gia sư");

            // HIỂN THỊ MENU THEO ROLE
            if (role.equals("STUDENT")) {
                System.out.println("3. Đặt lịch thuê Gia sư");
                System.out.println("4. Quản lý ví tiền (Nạp/Xem)");
                System.out.println("5. Đánh giá Gia sư");
            } else if (role.equals("TUTOR")) {
                System.out.println("6. Cập nhật mức phí cá nhân");
            } else if (role.equals("ADMIN")) {
                System.out.println("7. Duyệt hồ sơ Gia sư mới");
                System.out.println("8. Xóa Gia sư khỏi hệ thống");
                System.out.println("9. Quản lý toàn bộ Đơn đặt lịch (Booking)");
            }
            System.out.println("0. Đăng xuất");
            System.out.print("👉 Lựa chọn của bạn: ");

            String choice = sc.nextLine();
            if (choice.equals("0")) {
                auth.logout();
                break;
            }

            switch (choice) {
                case "1":
                    System.out.println("\n--- DANH SÁCH GIA SƯ ---");
                    tm.showAllTutors();
                    break;
                case "2":
                    System.out.print("🔍 Nhập môn học cần tìm: ");
                    tm.searchBySubject(sc.nextLine());
                    break;
                case "3":
                    if (role.equals("STUDENT")) {
                        System.out.print("🆔 Nhập ID Gia sư muốn thuê: ");
                        String tid = sc.nextLine();
                        bm.createBooking(user.getId(), tid);
                    } else System.out.println("❌ Chỉ Học viên mới có quyền đặt lịch!");
                    break;
                case "4":
                    if (role.equals("STUDENT")) {
                        System.out.println("💰 Số dư hiện tại: " + user.getBalance() + "đ");
                        System.out.print("💵 Nhập số tiền muốn nạp thêm: ");
                        user.updateBalance(Double.parseDouble(sc.nextLine()));
                        System.out.println("✅ Nạp tiền thành công!");
                    } break;
                case "5":
                    if (role.equals("STUDENT")) {
                        System.out.print("🆔 Nhập ID Gia sư cần đánh giá: "); String id = sc.nextLine();
                        System.out.print("⭐ Số sao (1-5): ");
                        tm.rateTutor(id, Double.parseDouble(sc.nextLine()));
                    } break;
                case "6":
                    if (role.equals("TUTOR")) {
                        System.out.print("💰 Nhập mức phí mới mỗi giờ: ");
                        tm.updateHourlyRate(user.getId(), Double.parseDouble(sc.nextLine()));
                    } break;
                case "7":
                    if (role.equals("ADMIN")) {
                        System.out.print("🆔 Nhập ID Gia sư cần duyệt: ");
                        tm.approveTutor(sc.nextLine());
                    } break;
                case "8":
                    if (role.equals("ADMIN")) {
                        System.out.print("🆔 Nhập ID Gia sư cần xóa: ");
                        tm.deleteTutor(sc.nextLine());
                    } break;
                case "9":
                    if (role.equals("ADMIN")) {
                        bm.showAllBookings();
                    } break;
                default:
                    System.out.println("❌ Lựa chọn không hợp lệ hoặc bạn không có quyền!");
            }
        }
    }
}