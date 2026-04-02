package main;

import java.util.*;

public class StuCompareCourse implements Comparator<Student> {

    @Override
    public int compare(Student stu1, Student stu2) {
        // Sort by course first
        int courseOrder = stu1.getCourse().compareToIgnoreCase(stu2.getCourse());

        // If courses are the same, sort by last name
        if (courseOrder == 0) {
            int lastNameOrder = stu1.getLastname().compareTo(stu2.getLastname());
            
            // If last names are the same, sort by first name
            if (lastNameOrder != 0) {
                return lastNameOrder;
            }
            return stu1.getFirstname().compareTo(stu2.getFirstname());
        } 
        
        return courseOrder;
    }
}