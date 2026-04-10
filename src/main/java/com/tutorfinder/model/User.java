package com.tutorfinder.model;

public class User {
    // Các thuộc tính
    protected String id;
    protected String fullName;
    protected String email;
    protected String phoneNumber;
    protected String password;

    // Constructor
    public User() {}

    public User(String id, String fullName, String email, String phoneNumber, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    // Getter and Setter
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // In thông tin cơ bản để kiểm tra
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + fullName);
        System.out.println("Email: " + email);
    }
}