package com.tutorfinder.model;

public abstract class User {
    protected String id;
    protected String fullName;
    protected String email;
    protected String password; // Cho UC02
    protected double balance;  // Cho UC06 (Ví ảo)

    public User(String id, String fullName, String email, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.balance = 0.0;
    }

    // Getter & Setter cần thiết
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public abstract void displayInfo();
}