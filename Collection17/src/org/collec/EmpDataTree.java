/*
 
24. Store Employee IDs in TreeSet
Problem Statement:
Store employee IDs in TreeSet and display in sorted order.
Input:
IDs = 105, 101, 110, 103
Output:
Sorted IDs = [101,103,105,110]
Explanation:
TreeSet stores elements in sorted order automatically.

 */

package org.collec;
import java.util.*;
public class EmpDataTree {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of employee");
		int n=sc.nextInt();
		
		TreeSet <Integer> ts=new TreeSet<>();
		System.out.println("Enter the employee ids");
		for(int i=0;i<n;i++)
		{
			ts.add(sc.nextInt());
		}
		System.out.println("ides after sorted"+ts);
		

	}

}
