package com.tutorfinder.model;

public class Tutor extends User {
    private String subject; // dạy môn gì
    private double hourlyRate; // bao tiền 1 giờ
    private boolean isApproved; // UC09: Mặc định là false
    private double rating;      // UC07: mấy sao

    public Tutor(String id, String fullName, String email, String password, String subject, double hourlyRate) {
        super(id, fullName, email, password);
        this.subject = subject;
        this.hourlyRate = hourlyRate;
        this.isApproved = false; // Đợi Admin duyệt
        this.rating = 0.0;
    }

    // Getter và Setter
    public String getSubject() { return subject; }
    public boolean isApproved() { return isApproved; }
    public void setApproved(boolean approved) { isApproved = approved; }
    public double getHourlyRate() { return hourlyRate; }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public String getId() {
        return id;
    }

    @Override
    public void displayInfo() {
        String status = isApproved ? "Đã duyệt" : "Chờ duyệt";
        System.out.println("[" + status + "] Gia sư: " + fullName + " - Môn: " + subject + " - Giá: " + hourlyRate + "đ - Rating: " + rating + "*");
    }
}