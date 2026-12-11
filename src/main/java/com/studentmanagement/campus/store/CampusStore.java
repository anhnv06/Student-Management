package com.studentmanagement.campus.store;

import com.studentmanagement.campus.model.Course;
import com.studentmanagement.campus.model.Enrollment;
import com.studentmanagement.campus.model.EnrollmentStatus;
import com.studentmanagement.campus.model.Student;
import java.util.ArrayList;
import java.util.List;

public class CampusStore {
    private final List<Student> students = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final List<Enrollment> enrollments = new ArrayList<>();
    private long nextStudentId = 1;
    private long nextCourseId = 1;
    private long nextEnrollmentId = 1;

    public Student addStudent(String fullName, String email) {
        Student candidate = new Student(nextStudentId, fullName, email);
        for (Student s: students) {
            if (s.getEmail().equals(candidate.getEmail())) {
                throw new IllegalStateException("Email đã tồn tại");
            }
        }
        nextStudentId++;
        students.add(candidate);
        return candidate;
    }

    public Course addCourse(String title, int capacity) {
        Course c = new Course(nextCourseId++, title, capacity);
        courses.add(c);
        return c;
    }

    public Enrollment enroll(long studentId, long courseId) {
        Student student = requireStudent(studentId);
        Course course = requireCourse(courseId);

        int activeOnCourse = 0;
        for (Enrollment e: enrollments) {
            if (!e.getCourse().equals(course) || e.getStatus() == EnrollmentStatus.CANCELED) {
                continue;
            }
            if (e.getStudent().equals(student)) {
                throw new IllegalStateException("Đã đăng ký khóa này");
            }
            activeOnCourse++;
        }
        if (activeOnCourse >= course.getCapacity()) {
            throw new IllegalStateException("Khóa đã đủ sĩ số");
        }

        Enrollment created = new Enrollment(nextEnrollmentId++, student, course);
        enrollments.add(created);
        return created;
    }

    public void approveEnrollment(long enrollmentId) {
        requireEnrollment(enrollmentId).approve();
    }

    public void cancelEnrollment(long enrollmentId) {
        requireEnrollment(enrollmentId).cancel();
    }

    public List<Student> listStudents() {
        return List.copyOf(students);
    }

    public List<Course> listCourses() {
        return List.copyOf(courses);
    }

    public List<Enrollment> listEnrollments() {
        return List.copyOf(enrollments);
    }

    private Student requireStudent(long id) {
        for (Student s: students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new IllegalArgumentException("Không có student id=" + id);
    }

    private Course requireCourse(long id) {
        for (Course c: courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new IllegalArgumentException("Không có course id=" + id);
    }

    private Enrollment requireEnrollment(long id) {
        for (Enrollment e: enrollments) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw new IllegalArgumentException("Không có enrollment id=" + id);
    }
}