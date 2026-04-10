package com.tutorfinder.service;

import com.tutorfinder.model.User;
import com.tutorfinder.model.Student;
import com.tutorfinder.model.Tutor;
import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private List<User> allUsers = new ArrayList<>();
    private User currentUser = null;

    public AuthService(TutorManager tutorManager) {
        // Tạo sẵn 1 tài khoản Admin mặc định
        allUsers.add(new User("AD01", "Hieu Admin", "admin@gamil.com", "admin123", "ADMIN") {
            @Override
            public void displayInfo() {
                System.out.println("Tài khoản quản trị viên.");
            }
        });
    }

    public void registerStudent(String id, String name, String email, String pass) {
        Student s = new Student(id, name, email, pass, 12); // Mặc định lớp 12
        allUsers.add(s);
        System.out.println("✅ Đăng ký Học viên thành công!");
    }

    public void registerTutor(String id, String name, String email, String pass, String sub, double rate, TutorManager manager) {
        Tutor t = new Tutor(id, name, email, pass, sub, rate);
        allUsers.add(t);
        manager.addTutor(t); // Đồng bộ sang TutorManager để quản lý danh sách gia sư
        System.out.println("✅ Đăng ký Gia sư thành công! (Chờ duyệt)");
    }

    public boolean login(String email, String password) {
        for (User u : allUsers) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                currentUser = u;
                System.out.println("🔓 Đăng nhập thành công! Vai trò: " + u.getRole());
                return true;
            }
        }
        System.out.println("❌ Sai email hoặc mật khẩu!");
        return false;
    }

    public void logout() { currentUser = null; }
    public User getCurrentUser() { return currentUser; }
}