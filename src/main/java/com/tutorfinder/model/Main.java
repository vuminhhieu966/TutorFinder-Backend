package com.tutorfinder;

import com.tutorfinder.model.User;

public class Main {
    public static void main(String[] args) {
        // Tạo thử một đối tượng User
        User testUser = new User("001", "Nguyen Van A", "tutor@gmail.com", "0987654321", "123456");

        // Gọi hàm hiển thị thông tin để xem kết quả
        System.out.println("--- KẾT QUẢ KIỂM TRA ĐỐI TƯỢNG USER ---");
        testUser.displayInfo();
    }
}