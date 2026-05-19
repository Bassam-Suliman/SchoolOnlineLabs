package com.bootcamp.onlineschool.model.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

public class StudentGpaNameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        if(s1 == null && s2 == null) return 0;
        if(s1 == null) return 1;
        if(s2 == null) return -1;
        int gpaComparison = Double.compare(s2.getGpa(), s1.getGpa());
        if (gpaComparison != 0) {
            return gpaComparison;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
    
}
