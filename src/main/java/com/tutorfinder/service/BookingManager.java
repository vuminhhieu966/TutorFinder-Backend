package com.tutorfinder.service;

import com.tutorfinder.model.Booking;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {
    private List<Booking> bookings = new ArrayList<>();

    public void createBooking(String studentId, String tutorId) {
        Booking newBooking = new Booking(studentId, tutorId);
        bookings.add(newBooking);
        System.out.println("✅ Đã tạo đơn đặt lịch thành công!");
        newBooking.displayBooking();
    }

    public void showAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("Chưa có yêu cầu đặt lịch nào.");
            return;
        }
        System.out.println("--- DANH SÁCH ĐƠN ĐẶT LỊCH ---");
        for (Booking b : bookings) {
            b.displayBooking();
        }
    }
}