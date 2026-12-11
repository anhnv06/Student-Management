package com.studentmanagement.campus.model;

import java.util.Locale;
import java.util.Objects;

public final class Student {
    private final long id;
    private final String fullName;
    private final String email;

    public Student(long id, String fullName, String email) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("fullName bắt buộc");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email bắt buộc");
        }
        this.id = id;
        this.fullName = fullName.strip();
        this.email = email.strip().toLowerCase(Locale.ROOT);
    }

    public long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Student[id=%d, name=%s, email=%s]".formatted(id, fullName, email);
    }
}