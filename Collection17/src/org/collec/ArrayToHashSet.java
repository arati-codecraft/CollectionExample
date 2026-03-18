/*
 * 7. Convert Array to HashSet
Problem Statement:
Convert a given integer array into a HashSet and display elements.
Input:
Array = 5 10 15 5 20
Output:
Set = [5, 10, 15, 20]
Explanation:
Add array elements into HashSet.

 */
package org.collec;

import java.util.*;

public class ArrayToHashSet {

	public static void main(String[] args) 
	{
       Scanner sc=new Scanner(System.in);
        
		System.out.println("Enter the size of arrray");
		int s=sc.nextInt();
		int arr[]=new int[s];
		System.out.println("Enter the elements of array");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		HashSet<Integer> set=new HashSet<>();
		
		for(int num:arr)
		{
			set.add(num);
		}
		
		System.out.println("set"+set);

	}

}
