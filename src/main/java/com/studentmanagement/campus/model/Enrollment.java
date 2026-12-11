package com.studentmanagement.campus.model;

public class Enrollment {
    private final long id;
    private final Student student;
    private final Course course;
    private EnrollmentStatus status;

    public Enrollment(long id, Student student, Course course) {
        if (student == null || course == null) {
            throw new IllegalArgumentException("student/course bắt buộc");
        }
        this.id = id;
        this.student = student;
        this.course = course;
        this.status = EnrollmentStatus.PENDING;
    }

    public long getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void approve() {
        if (status == EnrollmentStatus.CANCELED) {
            throw new IllegalStateException("Không duyệt enrollment đã hủy");
        }
        if (status == EnrollmentStatus.APPROVED) {
            return; // idempotent
        }
        this.status = EnrollmentStatus.APPROVED;
    }

    public void cancel() {
        this.status = EnrollmentStatus.CANCELED;
    }

    @Override
    public String toString() {
        return "Enrollment[id=%d, student=%s, course=%s, status=%s]"
                .formatted(id, student.getFullName(), course.getTitle(), status);
    }
}