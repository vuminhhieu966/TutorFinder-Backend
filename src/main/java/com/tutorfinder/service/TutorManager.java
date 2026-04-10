package com.tutorfinder.service;

import com.tutorfinder.model.Tutor;
import java.util.ArrayList;
import java.util.List;

public class TutorManager {
    private List<Tutor> tutorList = new ArrayList<>();

    public void addTutor(Tutor tutor) {
        tutorList.add(tutor);
    }

    public void showAllTutors() {
        for (Tutor t : tutorList) {
            t.displayInfo();
        }
    }

    public void searchBySubject(String subject) {
        for (Tutor t : tutorList) {
            if (t.getSubject().toLowerCase().contains(subject.toLowerCase())) {
                t.displayInfo();
            }
        }
    }

    public void updateHourlyRate(String id, double newRate) {
        for (Tutor t : tutorList) {
            if (t.getId().equals(id)) {
                t.setHourlyRate(newRate);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy ID!");
    }

    public void deleteTutor(String id) {
        tutorList.removeIf(t -> t.getId().equals(id));
        System.out.println("Đã xóa xong!");
    }
    // UC09: Admin duyệt gia sư
    public void approveTutor(String tutorId) {
        for (Tutor t : tutorList) {
            if (t.getId().equals(tutorId)) {
                if (t.isApproved()) {
                    System.out.println("Gia sư này đã được duyệt từ trước rồi!");
                } else {
                    t.setApproved(true);
                    System.out.println("Thành công: Đã duyệt hồ sơ cho gia sư " + t.getFullName());
                }
                return;
            }
        }
        System.out.println("Lỗi: Không tìm thấy gia sư có ID " + tutorId);
    }
    // đánh giá gia sư
    public void rateTutor(String id, double stars) {
        if (stars < 1 || stars > 5) {
            System.out.println("Số sao 1 đến 5!");
            return;
        }
        for (Tutor t : tutorList) {
            if (t.getId().equals(id)) {
                t.addRating(stars);
                System.out.println("Đã đánh giá " + stars + " sao cho gia sư " + t.getFullName());
                return;
            }
        }
        System.out.println("Không tìm thấy ID gia sư.");
    }
}