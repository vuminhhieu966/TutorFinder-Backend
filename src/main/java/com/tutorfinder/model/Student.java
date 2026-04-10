package com.tutorfinder.model;

public class Student extends User {
    private int grade; // Học lớp mấy (1-12)

    public Student(String id, String fullName, String email, String password, int grade) {
        // super gọi constructor của User (id, fullName, email, password)
        super(id, fullName, email, password);
        this.grade = grade;
    }

    // Getter và Setter
    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Thông tin Học viên ===");
        System.out.println("ID: " + id);
        System.out.println("Tên: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Lớp: " + grade);
        System.out.println("Số dư ví: " + balance + " VNĐ");
    }
}