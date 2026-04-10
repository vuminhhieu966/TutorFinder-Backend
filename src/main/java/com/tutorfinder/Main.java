package com.tutorfinder.model;

import com.tutorfinder.model.User;

public class Main {
    public static void main(String[] args) {
        TutorManager manager = new TutorManager();

        // Thêm dữ liệu mồi (Mock data)
        manager.addTutor(new Tutor("T01", "Thay Giao Ba", "ba@gmail.com", "Toan 12", 150000));
        manager.addTutor(new Tutor("T02", "Co Giao Thao", "thao@gmail.com", "Tieng Anh", 200000));

        // Thử tìm kiếm
        manager.searchBySubject("Toan");
    }
}