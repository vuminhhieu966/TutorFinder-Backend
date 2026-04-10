package com.tutorfinder.model;

public class Student extends User {
    private int grade; // Khối lớp (ví dụ: lớp 12, lớp đại học)

    public Student(String id, String fullName, String email, String password, int grade) {
        // Truyền role "STUDENT" lên lớp cha
        super(id, fullName, email, password, "STUDENT");
        this.grade = grade;
    }

    public int getGrade() { return grade; }

    @Override
    public void displayInfo() {
        System.out.println("[Học viên] ID: " + id + " | Tên: " + fullName +
                " | Lớp: " + grade + " | Email: " + email +
                " | Số dư: " + balance + "đ");
    }
}