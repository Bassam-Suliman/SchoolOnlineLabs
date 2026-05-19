package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Class Tests")
public class CourseTest {
    
    private Course course;

    @BeforeEach
    public void setUp() {
        course = new Course("CSE101", "Introduction to Computer Science", 3);
    }

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation() {
        assertNotNull(course);
        assertEquals("CSE101", course.getCourseId());
        assertEquals("Introduction to Computer Science", course.getName());
        assertEquals(3, course.getCredits());
    }

    @Test
    @DisplayName("Should set and get Course ID correctly")
    public void testCourseIdSetterGetter() {
        course.setCourseId("CSE102");
        assertEquals("CSE102", course.getCourseId());
        
        course.setCourseId("CSE103");
        assertEquals("CSE103", course.getCourseId());
    }

    @Test
    @DisplayName("Should set and get Credits correctly")
    public void testCreditsSetterGetter() {
        course.setCredits(4);
        assertEquals(4, course.getCredits());
        
        course.setCredits(5);
        assertEquals(5, course.getCredits());
    }

    @Test
    @DisplayName("Should throw exception for invalid Credits")
    public void testInvalidCredits() {
        assertThrows(IllegalArgumentException.class, () -> course.setCredits(0));
        assertThrows(IllegalArgumentException.class, () -> course.setCredits(-3));
    }

    @Test
    @DisplayName("Should set and get Name correctly")
    public void testNameSetterGetter() {
        course.setName("Data Structures");
        assertEquals("Data Structures", course.getName());
        
        course.setName("Algorithms");
        assertEquals("Algorithms", course.getName());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        String expected = "Course{id='CSE101', name='Introduction to Computer Science', credits='3'}";
        assertEquals(expected, course.toString());
    }

    
    @Test
    @DisplayName("Should compare courses by ID")
    public void testEqualsAndHashCode() {
        Course course2 = new Course("CSE101", "Different Course", 4);
        Course course3 = new Course("CSE102", "Introduction to Computer Science", 3);
        
        assertEquals(course, course2);
        assertNotEquals(course, course3);
        assertEquals(course.hashCode(), course2.hashCode());
    }
}
