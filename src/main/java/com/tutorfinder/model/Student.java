package com.tutorfinder.model;

public class Student extends User {
    private int grade; // học lớp mấy

    public Student(String id, String fullName, String email, int grade) {
        super(id, fullName, email, "", "");
        this.grade = grade;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Grade: " + grade);
    }
}