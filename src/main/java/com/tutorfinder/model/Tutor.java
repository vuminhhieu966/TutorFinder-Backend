package com.tutorfinder.model;

public class Tutor extends User {
    private String subject; // dạy môn gì
    private double hourlyRate; // bao tiền 1 giờ
    private boolean isApproved; // UC09: Mặc định là false
    private double rating;      // UC07: mấy sao
    private int reviewCount = 0; // Số lượt đánh giá
    private double totalStars = 0; // Tổng số sao tích lũy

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
    public void addRating(double stars) {
        this.reviewCount++;
        this.totalStars += stars;
        this.rating = this.totalStars / this.reviewCount; // Tính lại điểm trung bình
    }

    @Override
    public void displayInfo() {
        String status = isApproved ? "Đã duyệt" : "Chờ duyệt";
        // Thêm [ID: " + id + "] vào đầu dòng
        System.out.println("[" + status + "] ID: " + id + " | Gia sư: " + fullName + " - Môn: " + subject + " - Giá: " + hourlyRate + "đ - Rating: " + rating + "*");
    }
}