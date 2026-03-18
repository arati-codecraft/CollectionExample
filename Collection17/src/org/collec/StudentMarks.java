/*
 * 9. Store Student Names and Marks using HashMap
Problem Statement:
Store 5 student names and their marks in HashMap and display all records.
Input:
Amit = 80
Ravi = 70
Output:
Amit → 80
Ravi → 70

Explanation:
Use HashMap<String, Integer>.

 */
package org.collec;
import java.util.*;
public class StudentMarks 
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		HashMap<String,Integer> hm=new HashMap<>();
		System.out.println("Enter the number of Student");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			System.out.print("Enter name of student " + i + ": ");
            String name = sc.next();

            System.out.print("Enter marks of " + name + ": ");
            int marks = sc.nextInt();

            hm.put(name, marks);
		}
		System.out.println("\nStudent Records:");

        for (Map.Entry<String, Integer> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
	}

}
