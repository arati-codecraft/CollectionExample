/*
 * 15. Find Key with Highest Value in HashMap
Problem Statement:
Find the student with highest marks using HashMap.
Input:
A = 60
B = 90
C = 75
Output:
Topper = B
Explanation:
Iterate using entrySet() and compare values.

 */
package org.collec;

import java.util.*;

public class HighValMap {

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
            String topper = "";
            int maxMarks = Integer.MIN_VALUE;
            
            for (Map.Entry<String, Integer> entry : hm.entrySet()) {

                if (entry.getValue() > maxMarks) {
                    maxMarks = entry.getValue();
                    topper = entry.getKey();
                }
            
            System.out.println("\nTopper = " + topper);
            System.out.println("Highest Marks = " + maxMarks);
		}
	}

}
