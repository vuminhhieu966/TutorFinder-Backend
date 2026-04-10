package com.tutorfinder.model;

public abstract class User {
    protected String id;
    protected String fullName;
    protected String email;
    protected String password;
    protected String role; // "ADMIN", "STUDENT", "TUTOR"
    protected double balance;

    public User(String id, String fullName, String email, String password, String role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.balance = 0.0;
    }

    // Các hàm Getter/Setter cơ bản
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public double getBalance() { return balance; }

    // Logic ví tiền: amount dương là nạp, âm là trừ
    public boolean updateBalance(double amount) {
        if (this.balance + amount < 0) {
            System.out.println("❌ Số dư tài khoản không đủ!");
            return false;
        }
        this.balance += amount;
        return true;
    }

    // Hàm trừu tượng để các lớp con tự định nghĩa cách hiển thị thông tin
    public abstract void displayInfo();
}