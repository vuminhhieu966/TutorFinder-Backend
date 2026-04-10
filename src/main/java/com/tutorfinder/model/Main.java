package com.tutorfinder.model;

import com.tutorfinder.model.User;

public class Main {
    public static void main(String[] args) {
        Tutor tutor = new Tutor("T01", "Mr. hoa", "hoa@edu.com", "toán", 200000);
        Student student = new Student("S01", "Hieu Vu", "hieu@student.com", 9);

        tutor.displayInfo();
        System.out.println("----------------");
        student.displayInfo();
    }
}