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
}