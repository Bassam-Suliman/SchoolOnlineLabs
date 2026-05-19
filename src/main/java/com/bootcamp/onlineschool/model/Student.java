package com.bootcamp.onlineschool.model;

import java.util.*;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private double gpa;
    private List<Course> enrolledCourses;
    
    // Constructor with required fields
    public Student(String studentId, String name, int age, String email) {
        setId(studentId);
        setName(name);
        setAge(age);
        setEmail(email);
        this.gpa = 0.0;
        this.enrolledCourses = new ArrayList<>();
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, int age, String email, double gpa) {
        setId(studentId);
        setName(name);
        setAge(age);
        setEmail(email);
        this.gpa = gpa;
        this.enrolledCourses = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Student";
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    
    public void enrollInCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (enrolledCourses.contains(course)) {
            throw new IllegalArgumentException("Student is already enrolled in this course");
        }
        enrolledCourses.add(course);
    }

    public void dropCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!enrolledCourses.contains(course)) {
            throw new IllegalArgumentException("Student is not enrolled in this course");
        }
        enrolledCourses.remove(course);
    }

    public List<Course> getEnrolledCourses() {
        return Collections.unmodifiableList(enrolledCourses);
    }

    public int getTotalCredits() {
        return enrolledCourses.stream().mapToInt(Course::getCredits).sum();
    }

    private int getGradeValue(String grade) {
        if (grade == null) {
            return -1;
        }
        
        switch (grade.toUpperCase().trim()) {
            case "A": return 4;
            case "B": return 3;
            case "C": return 2;
            case "D": return 1;
            case "F": return 0;
            default: return -1;
        }
    }

    public double calculateGpa(Map<Course, String> grades) {
        if (enrolledCourses.isEmpty()) {
            return 0.0;
        }

        double totalGradePoints = enrolledCourses.stream()
                .mapToInt(course -> getGradeValue(grades.getOrDefault(course, "F"))
                * course.getCredits())
                .sum();
        int totalCredits = getTotalCredits();

        setGpa(totalGradePoints > 0 ? totalGradePoints / totalCredits : 0.0);
        return getGpa();
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', age='%d', email='%s', gpa=%.2f}", 
                getId(), getName(), getAge(), getEmail(), getGpa());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(getId(), student.getId());
    }
    
}
