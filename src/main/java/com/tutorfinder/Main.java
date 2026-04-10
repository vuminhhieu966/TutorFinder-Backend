package com.tutorfinder;

import com.tutorfinder.model.Tutor;
import com.tutorfinder.model.Student;
import com.tutorfinder.service.TutorManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TutorManager manager = new TutorManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        // Thêm vài dữ liệu mẫu để test cho nhanh
        manager.addTutor(new Tutor("T01", "Thay Ba", "ba@gmail.com", "123", "Toán", 150000));
        manager.addTutor(new Tutor("T02", "Co Thao", "thao@gmail.com", "123", "Anh", 200000));

        do {
            System.out.println("\n===== HỆ THỐNG TUTORFINDER =====");
            System.out.println("1. Xem danh sách tất cả Gia sư (UC03)");
            System.out.println("2. Tìm kiếm Gia sư theo môn (UC03)");
            System.out.println("3. Cập nhật học phí (UC08)");
            System.out.println("4. Xóa gia sư (UC10 - Admin)");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            sc.nextLine(); // Chống trôi lệnh

            switch (choice) {
                case 1:
                    manager.showAllTutors();
                    break;
                case 2:
                    System.out.print("Nhập môn học cần tìm: ");
                    String mon = sc.nextLine();
                    manager.searchBySubject(mon);
                    break;
                case 3:
                    System.out.print("Nhập ID gia sư: ");
                    String idUpdate = sc.nextLine();
                    System.out.print("Nhập giá tiền mới: ");
                    double giaMoi = sc.nextDouble();
                    manager.updateHourlyRate(idUpdate, giaMoi);
                    break;
                case 4:
                    System.out.print("Nhập ID gia sư cần xóa: ");
                    String idXoa = sc.nextLine();
                    manager.deleteTutor(idXoa);
                    break;
                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng dịch vụ!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}