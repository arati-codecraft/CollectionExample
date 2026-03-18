/*
 * 12. Check Element Exists in Set
Problem Statement:
Check whether a given number exists in HashSet.
Input:
Set = [10,20,30]
Check = 20
Output:
Element Found
Explanation:
Use set.contains().

 */
package org.collec;
import java.util.*;
public class ElexitsInSet {

	public static void main(String[] args) 
	{
      Scanner sc=new Scanner (System.in);
       
		HashSet<Integer> set=new HashSet<>();
		
		System.out.println("Enter the size");
		int s=sc.nextInt();
		
		System.out.println("Enter the Elements");
		
		for(int i=0;i<s;i++)
		{
			set.add(sc.nextInt());
		}
		System.out.println("Enter the element you want to search");
		int el=sc.nextInt();
		if(set.contains(el))
		{
			System.out.println("Element found ");
		}
		else
		{
			System.out.println("Element not  found ");
		}
		
	}

}
