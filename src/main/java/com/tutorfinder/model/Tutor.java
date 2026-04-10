package com.tutorfinder.model;

public class Tutor extends User {
    private String subject; // Môn học dạy
    private double hourlyRate; // Giá tiền mỗi giờ

    public Tutor(String id, String fullName, String email, String subject, double hourlyRate) {
        // Gọi Constructor của lớp cha (User)
        super(id, fullName, email, "", "");
        this.subject = subject;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Gọi lại hàm in của cha
        System.out.println("Subject: " + subject);
        System.out.println("Rate: " + hourlyRate + " VND/h");
    }
}