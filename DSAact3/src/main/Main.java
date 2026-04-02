/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static Scanner scan;

    public static void main(String[] args) throws FileNotFoundException{
        
        scan = new Scanner(new File("student.txt")); //Make scanner take input from the file "student.txt"
        ArrayList<Student> studentList = new ArrayList<>();
        
        while(scan.hasNext()) {
            
            // temp variables for object intialization
            String lastName = scan.nextLine();   
            String firstName = scan.nextLine();
            char gender = scan.nextLine().charAt(0);
            String course = scan.nextLine();
            int yearlevel = scan.nextInt();
            double qpi = scan.nextDouble();
            
            if(scan.hasNext()) {
                scan.nextLine(); // consume new line left by switching from double to string data type
            }
            
            // initialize the temporary student object and add it to the array list
            Student temp = new Student(lastName, firstName, course, gender, yearlevel, qpi);
            studentList.add(temp);
        }
        
        StuCompareCourse courses = new StuCompareCourse();
        studentList.sort(courses);
        displayArrList(studentList);
    }
    
    // function for printing the array in a tabular form
    public static void displayArrList(ArrayList<Student> students) {
        System.out.println("=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=[Student List]=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=");
        
        for(int k = 0; k < students.size(); k++) {
            System.out.println(students.get(k).toString());
        }
        
        System.out.println("=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+");
    }
}
