package com.studentmanagement.campus.app;

import com.studentmanagement.campus.model.Course;
import com.studentmanagement.campus.model.Enrollment;
import com.studentmanagement.campus.model.Student;
import com.studentmanagement.campus.store.CampusStore;
import java.util.Scanner;

public class CampusCli {

    public static void main(String[] args) {
        CampusStore store = new CampusStore();
        seed(store);

        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                if (!sc.hasNextLine()) {
                    break;
                }
                String choice = sc.nextLine().strip();
                try {
                    switch (choice) {
                        case "1" -> addStudent(sc, store);
                        case "2" -> addCourse(sc, store);
                        case "3" -> enroll(sc, store);
                        case "4" -> approve(sc, store);
                        case "5" -> cancel(sc, store);
                        case "6" -> listAll(store);
                        case "0" -> running = false;
                        default -> System.out.println("Lựa chọn không hợp lệ");
                    }
                } catch (RuntimeException ex) {
                    System.out.println("Lỗi: " + ex.getMessage());
                }
            }
        }
        System.out.println("Bye.");
    }

    static void seed(CampusStore store) {
        store.addStudent("An Nguyen", "an@gmail.com");
        store.addStudent("Binh Tran", "binh@gmail.com");
        store.addCourse("Java", 20);
        store.addCourse("Python", 30);
        store.enroll(1, 1);
        System.out.println("Seed: 2 students, 2 courses, 1 enrollment PENDING");
    }

    static void printMenu() {
        System.out.print("""
 --- Campus ---
 1) Thêm sinh viên
 2) Thêm khóa học
 3) Đăng ký
 4) Duyệt enrollment
 5) Hủy enrollment
 6) Liệt kê
 0) Thoát
 Chọn:\s""");
    }

    static void addStudent(Scanner sc, CampusStore store) {
        System.out.print("Họ tên: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.println("OK " + store.addStudent(name, email));
    }

    static void addCourse(Scanner sc, CampusStore store) {
        System.out.print("Tiêu đề: ");
        String title = sc.nextLine();
        System.out.print("Sĩ số: ");
        int cap = Integer.parseInt(sc.nextLine().strip());
        System.out.println("OK " + store.addCourse(title, cap));
    }

    static void enroll(Scanner sc, CampusStore store) {
        System.out.print("Student id: ");
        long sid = Long.parseLong(sc.nextLine().strip());
        System.out.print("Course id: ");
        long cid = Long.parseLong(sc.nextLine().strip());
        System.out.println("OK " + store.enroll(sid, cid));
    }

    static void approve(Scanner sc, CampusStore store) {
        System.out.print("Enrollment id: ");
        long id = Long.parseLong(sc.nextLine().strip());
        store.approveEnrollment(id);
        System.out.println("Approved.");
    }

    static void cancel(Scanner sc, CampusStore store) {
        System.out.print("Enrollment id: ");
        long id = Long.parseLong(sc.nextLine().strip());
        store.cancelEnrollment(id);
        System.out.println("Canceled.");
    }

    static void listAll(CampusStore store) {
        System.out.println("Students:");
        for (Student s: store.listStudents()) {
            System.out.println(" " + s);
        }
        System.out.println("Courses:");
        for (Course c: store.listCourses()) {
            System.out.println(" " + c);
        }
        System.out.println("Enrollments:");
        for (Enrollment e: store.listEnrollments()) {
            System.out.println(" " + e);
        }
    }
}