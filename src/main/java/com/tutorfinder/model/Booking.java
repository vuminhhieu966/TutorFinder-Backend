package com.tutorfinder.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private String bookingId;
    private String studentId;
    private String tutorId;
    private LocalDateTime bookingTime;
    private String status; // "PENDING", "CONFIRMED", "COMPLETED"

    public Booking(String studentId, String tutorId) {
        this.bookingId = "BK" + System.currentTimeMillis() % 10000;
        this.studentId = studentId;
        this.tutorId = tutorId;
        this.bookingTime = LocalDateTime.now();
        this.status = "PENDING";
    }

    public String getBookingId() { return bookingId; }
    public String getStudentId() { return studentId; }
    public String getTutorId() { return tutorId; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public void displayBooking() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Mã đơn: " + bookingId +
                " | Học viên: " + studentId +
                " | Gia sư: " + tutorId +
                " | Thời gian: " + bookingTime.format(formatter) +
                " | Trạng thái: " + status);
    }
}