package com.tutorfinder.service;

import com.tutorfinder.model.Booking;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {
    private List<Booking> bookingList = new ArrayList<>();

    public void createBooking(String studentId, String tutorId) {
        String bId = "BK" + (bookingList.size() + 1);
        Booking newBooking = new Booking(bId, studentId, tutorId);
        bookingList.add(newBooking);
        System.out.println("Đã gửi yêu cầu thuê gia sư " + tutorId);
    }

    public void showAllBookings() {
        System.out.println("\n--- DANH SÁCH ĐẶT LỊCH ---");
        if (bookingList.isEmpty()) System.out.println("Trống.");
        for (Booking b : bookingList) {
            b.displayBooking();
        }
    }
}