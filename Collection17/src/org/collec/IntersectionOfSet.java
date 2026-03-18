/*
 * 23. Find Intersection of Two Sets
Problem Statement:
Find intersection of two sets.
Input:
Set1 = [1,2,3]
Set2 = [2,3,4]
Output:
Intersection = [2,3]
Explanation:
Use retainAll().

 */
package org.collec;
import java.util.*;
public class IntersectionOfSet {

	public static void main(String[] args) 
	{
Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Size of set1");
		int s1=sc.nextInt();
		HashSet<Integer> set1=new HashSet<>();
		
		for(int i=0;i<s1;i++)
		{
			set1.add(sc.nextInt());
		}
		System.out.println("Enter the Size of set2");
		int s2=sc.nextInt();
		HashSet<Integer> set2=new HashSet<>();
		for(int i=0;i<s2;i++)
		{
			set2.add(sc.nextInt());
		}
		
		HashSet<Integer> inter=new HashSet<>(set1);
		inter.retainAll(set2);
		
		System.out.println("set1"+set1);
		System.out.println("set2"+set2);
		System.out.println("intersection "+inter);
		

	}

}
