package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
public class TeacherTest {
    private Teacher teacher;
    
    @BeforeEach
    public void setUp() {
        teacher = new Teacher("TCH001", "Jane Smith", 30, "jane@school.edu", "Computer Science");
    }
    
    @Test
    @DisplayName("Should create teacher with valid data")
    public void testTeacherCreation() {
        assertNotNull(teacher);
        assertEquals("TCH001", teacher.getId());
        assertEquals("Jane Smith", teacher.getName());
        assertEquals("jane@school.edu", teacher.getEmail());
        assertEquals("Computer Science", teacher.getDepartment());
        assertTrue(teacher.getCoursesTaught().isEmpty());
    }

    @Test
    @DisplayName("Should assign course to teacher")
    public void testAssignCourse() {
        Course course1 = new Course("CS101", "Intro to Computer Science", 12);
        Course course2 = new Course("CS102", "Data Structures", 12);
        teacher.assignCourse(course1);
        assertEquals(1, teacher.getCoursesTaught().size());
        teacher.assignCourse(course2);
        assertEquals(2, teacher.getCoursesTaught().size());
        assertTrue(teacher.getCoursesTaught().contains(course1));
        assertTrue(teacher.getCoursesTaught().contains(course2));
    }

    @Test
    @DisplayName("Should not assign null course")
    public void testAssignNullCourse() {
        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(null));
    }

    @Test
    @DisplayName("Should not assign duplicate course")
    public void testAssignDuplicateCourse() {
        Course course = new Course("CS101", "Intro to Computer Science", 12);
        teacher.assignCourse(course);
        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(course));
    }

    @Test
    @DisplayName("Should remove assigned course")
    public void testRemoveCourse() {
        Course course = new Course("CS101", "Intro to Computer Science", 12);
        teacher.assignCourse(course);
        teacher.removeCourse(course);
        assertTrue(teacher.getCoursesTaught().isEmpty());
    }

    @Test
    @DisplayName("Should not remove null course")
    public void testRemoveNullCourse() {
        assertThrows(IllegalArgumentException.class, () -> teacher.removeCourse(null));
    }

    @Test
    @DisplayName("Should not remove course not assigned")
    public void testRemoveUnassignedCourse() {
        Course course = new Course("CS101", "Intro to Computer Science", 12);
        assertThrows(IllegalArgumentException.class, () -> teacher.removeCourse(course));
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        String expected = "User{id='TCH001', name='Jane Smith', email='jane@school.edu'}";
        assertEquals(expected, teacher.toString());
    }

    @Test
    @DisplayName("Should have correct role")
    public void testGetRole() {
        assertEquals("Teacher", teacher.getRole());
    }
    
}
