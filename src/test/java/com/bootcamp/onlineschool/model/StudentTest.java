package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", 16, "john@school.edu");
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should have correct role")
    public void testGetRole() {
        assertEquals("Student", student.getRole());
    }
    
    @Test
    @DisplayName("Should set and get Age correctly")
    public void testAgeSetterGetter() {
        student.setAge(16);
        assertEquals(16, student.getAge());
        
        student.setAge(50);
        assertEquals(50, student.getAge());
        
        student.setAge(100);
        assertEquals(100, student.getAge());
    }

    @Test
    @DisplayName("Should throw exception for invalid Age")
    public void testInvalidAge() {
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());

        student = new Student("STU001", "John Doe", 16, "student@school.edu");
        
        Student invalidStudent = new Student("STU002", "Jane Doe", 16, "invalid-email");
        assertFalse(invalidStudent.isValidEmail());

        invalidStudent = new Student("STU002", "Jane Doe", 16, "student@gmail.com");
        assertFalse(invalidStudent.isValidEmail());
        
        invalidStudent = new Student("STU002", "Jane Doe", 16, "student@school.com");
        assertFalse(invalidStudent.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }

    @Test
    @DisplayName("Should enroll in courses")
    public void testEnrollInCourse() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 4);
        student.enrollInCourse(course1);
        student.enrollInCourse(course2);
        
        assertEquals(2, student.getEnrolledCourses().size());
        assertTrue(student.getEnrolledCourses().contains(course1));
        assertTrue(student.getEnrolledCourses().contains(course2));
    }

    @Test
    @DisplayName("Should throw exception for duplicate course enrollment")
    public void testEnrollInSameCourse() {
        Course course = new Course("CSE101", "Introduction to Computer Science", 3);
        student.enrollInCourse(course);
        
        assertThrows(IllegalArgumentException.class, () -> student.enrollInCourse(course));
    }

    @Test
    @DisplayName("Should drop courses")
    public void testDropCourse() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 4);
        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        student.dropCourse(course1);
        assertEquals(1, student.getEnrolledCourses().size());
        assertFalse(student.getEnrolledCourses().contains(course1));
        assertTrue(student.getEnrolledCourses().contains(course2));
    }

    @Test
    @DisplayName("Should throw exception for dropping non-enrolled course")
    public void testDropNonEnrolledCourse() {
        Course course = new Course("CSE101", "Introduction to Computer Science", 3);
        assertThrows(IllegalArgumentException.class, () -> student.dropCourse(course));
    }

    @Test
    @DisplayName("Should calculate gpa correctly")
    public void testCalculateGpa() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 4);
        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        Map<Course, String> grades = new HashMap<>();

        student.calculateGpa(grades);
        assertEquals(0.0, student.getGpa(), 0.01);

        grades.put(course1, "A");
        grades.put(course2, "B");

        student.calculateGpa(grades);
        assertEquals(3.42, student.getGpa(), 0.01);

        grades.put(course1, "A");
        grades.put(course2, "A");

        student.calculateGpa(grades);
        assertEquals(4.0, student.getGpa(), 0.01);

        grades.put(course1, "C");
        grades.put(course2, "lorem");

        student.calculateGpa(grades);
        assertEquals(0.28, student.getGpa(), 0.01);
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", 16, "different@school.edu");
        Student student3 = new Student("STU002", "John Doe", 16, "john@school.edu");
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }
}
