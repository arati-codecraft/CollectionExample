package org.question1;

import java.util.*;

 class StudentVector 
{
    public static void main (String args[])
    {
    	Vector<Student> students = new Vector<>(); 
    	
    	students.add(new Student(1, "Amit", 78));
    	students.add(new Student(2, "Neha", 85));
        students.add(new Student(3, "Rahul", 65));
        students.add(new Student(4, "Sneha", 90));
        
        
        System.out.println("Student Details:");
        for (Student s : students) {
            System.out.println(
                s.getid() + " " +
                s.getname() + " " +
                s.getMarks() + " Grade: " +
                s.getMarksAvg()
            );
        }

        // 2. Calculate average marks
        int total = 0;
        for (Student s : students) {
            total += s.getMarks();
        }

        double average = (double) total / students.size();
        System.out.println("\nAverage Marks: " + average);

        // 3. Display students scoring above average
        System.out.print("Above Average Students: ");
        for (Student s : students) {
            if (s.getMarks() > average) {
                System.out.print(s.getname() + " ");
            }
        }
        
    }
}
