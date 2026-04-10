package com.tutorfinder.service;

import com.tutorfinder.model.Tutor;
import java.util.ArrayList;
import java.util.List;

public class TutorManager {
    private List<Tutor> tutorList = new ArrayList<>();

    // Thêm gia sư vào danh sách
    public void addTutor(Tutor tutor) {
        tutorList.add(tutor);
    }

    // Hiển thị tất cả gia sư
    public void showAllTutors() {
        if (tutorList.isEmpty()) {
            System.out.println("Hiện chưa có gia sư nào.");
            return;
        }
        for (Tutor t : tutorList) {
            t.displayInfo();
        }
    }

    // Tìm kiếm theo môn học
    public void searchBySubject(String subject) {
        boolean found = false;
        for (Tutor t : tutorList) {
            if (t.getSubject().equalsIgnoreCase(subject) && t.isApproved()) {
                t.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy gia sư môn: " + subject);
    }

    // Admin duyệt gia sư
    public void approveTutor(String id) {
        for (Tutor t : tutorList) {
            if (t.getId().equals(id)) {
                t.setApproved(true);
                System.out.println("✅ Đã duyệt gia sư: " + t.getFullName());
                return;
            }
        }
        System.out.println("❌ Không tìm thấy ID gia sư.");
    }

    // Xóa gia sư
    public void deleteTutor(String id) {
        tutorList.removeIf(t -> t.getId().equals(id));
        System.out.println("✅ Đã thực hiện lệnh xóa.");
    }

    // Cập nhật giá (Cho Tutor)
    public void updateHourlyRate(String id, double newRate) {
        for (Tutor t : tutorList) {
            if (t.getId().equals(id)) {
                t.setHourlyRate(newRate);
                System.out.println("✅ Đã cập nhật học phí mới.");
                return;
            }
        }
    }

    // Đánh giá sao
    public void rateTutor(String id, double stars) {
        for (Tutor t : tutorList) {
            if (t.getId().equals(id)) {
                t.addRating(stars);
                System.out.println("✅ Cảm ơn bạn đã đánh giá!");
                return;
            }
        }
    }

    public List<Tutor> getTutorList() { return tutorList; }
}