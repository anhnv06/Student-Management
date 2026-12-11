package com.studentmanagement.campus.model;

public final class Course {
    private final long id;
    private final String title;
    private final int capacity;

    public Course(long id, String title, int capacity) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title bắt buộc");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity > 0");
        }
        this.id = id;
        this.title = title.strip();
        this.capacity = capacity;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return id == course.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }

    @Override
    public String toString() {
        return "Course[id=%d, title=%s, capacity=%d]".formatted(id, title, capacity);
    }
}