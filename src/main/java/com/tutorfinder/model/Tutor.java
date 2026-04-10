package com.tutorfinder.model;

public class Tutor extends User {
    private String subject;
    private double hourlyRate;
    private boolean isApproved;
    private double rating;
    private int reviewCount;
    private double totalStars;

    public Tutor(String id, String fullName, String email, String password, String subject, double hourlyRate) {
        // Truyền role "TUTOR" lên lớp cha
        super(id, fullName, email, password, "TUTOR");
        this.subject = subject;
        this.hourlyRate = hourlyRate;
        this.isApproved = false; // Mặc định gia sư mới đăng ký chưa được duyệt
        this.rating = 0.0;
        this.reviewCount = 0;
        this.totalStars = 0;
    }

    // Getters & Setters
    public String getSubject() { return subject; }
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double rate) { this.hourlyRate = rate; }
    public boolean isApproved() { return isApproved; }
    public void setApproved(boolean approved) { isApproved = approved; }
    public double getRating() { return rating; }

    // Logic tính sao trung bình
    public void addRating(double stars) {
        this.reviewCount++;
        this.totalStars += stars;
        this.rating = this.totalStars / this.reviewCount;
    }

    @Override
    public void displayInfo() {
        String status = isApproved ? "Đã duyệt" : "Chờ duyệt";
        System.out.println("[" + status + "] ID: " + id + " | Gia sư: " + fullName +
                " | Môn: " + subject + " | Giá: " + hourlyRate + "/h" +
                " | Đánh giá: " + String.format("%.1f", rating) + "*");
    }
}