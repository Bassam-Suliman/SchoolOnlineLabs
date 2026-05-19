package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import com.bootcamp.onlineschool.model.comparator.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {
    
    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;
    
    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson",16, "alice@school.edu", 3.8);
        student2 = new Student("STU002", "Bob Smith", 20, "bob@school.edu", 3.5);
        student3 = new Student("STU003", "Charlie Brown", 19, "charlie@school.edu", 3.9);
    }
    
    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.getStudentCount());
        
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
    }
    
    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }
    
    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", 20, "invalid-email");
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }
    
    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
        
        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }
    
    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());
        
        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }

    @Test
    @DisplayName("Should find student by Email")
    public void testFindStudentByEmail() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        Student result = registry.findStudentByEmail("bob@school.edu");
        assertNotNull(result);
        assertEquals("bob@school.edu".toLowerCase(), result.getEmail().toLowerCase());

        result = registry.findStudentByEmail("BOB@school.edu");
        assertNotNull(result);
        assertEquals("BOB@school.edu".toLowerCase(), result.getEmail().toLowerCase());
        
        result = registry.findStudentByEmail("Hamoda@school.edu");
        assertNull(result);

        result = registry.findStudentByEmail(null);
        assertNull(result);
    }

    @Test
    @DisplayName("Should find students by GPA range")
    public void testFindStudentsByGpaRange() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByGpaRange(3.0, 4.0);
        assertEquals(3, results.size());
        
        results = registry.findStudentsByGpaRange(3.6, 4.0);
        assertEquals(2, results.size());
        
        results = registry.findStudentsByGpaRange(3.0, 3.6);
        assertEquals(1, results.size());
        
        results = registry.findStudentsByGpaRange(4.0, 5.0);
        assertEquals(0, results.size());

        results = registry.findStudentsByGpaRange(4.0, 3.0);
        assertEquals(0, results.size());
    }
    
    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.getStudentCount());
        
        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }
    
    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }
    
    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }

    @Test
    @DisplayName("Should sort students by custom comparator")
    public void testSortCustom() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
        
        sorted = registry.getAllStudentsSorted(new StudentGpaNameComparator());
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
        
        registry.addStudent(new Student("STU004", "Boris Johnson", 18, "alice@school.edu", 3.8));
        sorted = registry.getAllStudentsSorted(new StudentGpaNameComparator());
        assertEquals(4, sorted.size());
        assertEquals("Charlie Brown", sorted.get(0).getName());
        assertEquals("Alice Johnson", sorted.get(1).getName());
        assertEquals("Boris Johnson", sorted.get(2).getName());
        assertEquals("Bob Smith", sorted.get(3).getName());
    }
    
    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());
        
        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());

        List<Student> noHighGpa = registry.getStudentsWithHighGpa(4.0);
        assertEquals(0, noHighGpa.size());
    }
    
    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }
    
    @Test
    @DisplayName("Should display Gpa distribution")
    public void testGetGpaDistribution() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        Map<String, Integer> distribution = registry.getGpaDistribution();
        assertEquals(2, distribution.size());
        assertEquals(2, distribution.getOrDefault("A", 0).intValue());
        assertEquals(1, distribution.getOrDefault("B", 0).intValue());
        assertEquals(0, distribution.getOrDefault("C", 0).intValue());
    }

    @Test
    @DisplayName("Should display top N students by GPA")
    public void testGetTopStudents() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> top2 = registry.getTopStudents(2);
        assertEquals(2, top2.size());
        assertEquals("Charlie Brown", top2.get(0).getName());
        assertEquals("Alice Johnson", top2.get(1).getName());
        
        List<Student> top5 = registry.getTopStudents(5);
        assertEquals(3, top5.size());

        List<Student> top0 = registry.getTopStudents(0);
        assertEquals(0, top0.size());

        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(-1));
    }

    @Test
    @DisplayName("Should display top students by percentile")
    public void testGetStudentsByGpaPercintile() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> top50Percent = registry.getStudentsByGpaPercintile(50);
        assertEquals(2, top50Percent.size());
        assertTrue(top50Percent.stream().anyMatch(s -> s.getName().equals("Charlie Brown")));
        assertTrue(top50Percent.stream().anyMatch(s -> s.getName().equals("Alice Johnson")));

        List<Student> top100Percent = registry.getStudentsByGpaPercintile(100);
        assertEquals(3, top100Percent.size());

        List<Student> top0Percent = registry.getStudentsByGpaPercintile(0);
        assertEquals(0, top0Percent.size());

        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercintile(-10));
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercintile(110));
    }

    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        registry.clear();
        assertEquals(0, registry.getStudentCount());
    }
}
