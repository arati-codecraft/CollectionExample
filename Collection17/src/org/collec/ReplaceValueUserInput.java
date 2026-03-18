
/*
 * 20. Replace Value in HashMap
Problem Statement:
Replace marks of a student in HashMap.
Input:
Ravi = 60
Update Ravi = 85
Output:
Ravi = 85
Explanation:
Use map.replace().

 */
package org.collec;
import java.util.*;
public class ReplaceValueUserInput {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> map = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Input students and marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            String name = sc.next();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            map.put(name, marks);
        }

        
        System.out.print("Enter name to update: ");
        String key = sc.next();

        System.out.print("Enter new marks: ");
        int newMarks = sc.nextInt();

        
        if (map.containsKey(key)) {
            map.replace(key, newMarks);
            System.out.println("Updated: " + key + " = " + map.get(key));
        } else {
            System.out.println("Student not found!");
        }

        sc.close();
    }
}