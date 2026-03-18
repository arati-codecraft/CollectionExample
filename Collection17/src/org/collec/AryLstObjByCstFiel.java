/*
 * 4. Sort ArrayList of Objects by Custom Field
Problem Statement:
Create a Student class (id, name, marks). Store objects in ArrayList and sort by marks in descending order.
Input:
(1, Amit, 70)
(2, Ravi, 85)
(3, Neha, 60)
Output:
//Ravi - 85
Amit - 70
Neha - 60
Explanation:
Use Comparator<Student>.

 */
package org.collec;

import java.util.*;

public class AryLstObjByCstFiel {

    // Make Student static
    static class Student {

        int id;
        String name;
        int marks;

        Student(int id, String name, int marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Input
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("ID: ");
            int id = sc.nextInt();

            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("Marks: ");
            int marks = sc.nextInt();

            // Fixed bracket here
            list.add(new Student(id, name, marks));
        }

        // Sort (Descending)
        Collections.sort(list, new Comparator<Student>() {

            public int compare(Student s1, Student s2) {
                return s2.marks - s1.marks;
            }
        });

        // Output
        System.out.println("\nSorted Students (By Marks Descending):");

        for (Student s : list) {
            System.out.println(s.name + " - " + s.marks);
        }

        sc.close();
    }
}  