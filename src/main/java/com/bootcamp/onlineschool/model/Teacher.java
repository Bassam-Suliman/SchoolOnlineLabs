package com.bootcamp.onlineschool.model;

import java.util.*;

public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught;
    
    public Teacher(String teacherId, String name, int age, String email, String department) {
        setId(teacherId);
        setName(name);
        setAge(age);
        setEmail(email);
        setDepartment(department);
        this.coursesTaught = new ArrayList<>();
    }
    
    @Override
    public String getRole() {
        return "Teacher";
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public void assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (coursesTaught.contains(course)) {
            throw new IllegalArgumentException("Teacher is already assigned to this course");
        }
        coursesTaught.add(course);
    }

    public void removeCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!coursesTaught.contains(course)) {
            throw new IllegalArgumentException("Teacher is not assigned to this course");
        }
        coursesTaught.remove(course);
    }

    public List<Course> getCoursesTaught() {
        return coursesTaught;
    }
}
