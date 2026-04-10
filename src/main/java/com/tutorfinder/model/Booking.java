package com.tutorfinder.model;

public class Booking {
    private String bookingId;
    private String studentId;
    private String tutorId;
    private String status; // PENDING, ACCEPTED, COMPLETED, CANCELLED

    public Booking(String bookingId, String studentId, String tutorId) {
        this.bookingId = bookingId;
        this.studentId = studentId;
        this.tutorId = tutorId;
        this.status = "PENDING"; // Khi mới đặt luôn là chờ duyệt
    }

    public void setStatus(String status) { this.status = status; }
    public String getStatus() { return status; }

    public void displayBooking() {
        System.out.println("Mã đặt lịch: " + bookingId + " | Học viên ID: " + studentId + " | Gia sư ID: " + tutorId + " | Trạng thái: " + status);
    }
}