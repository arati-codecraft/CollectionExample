/*
 * 1. Remove Duplicate Elements from Array using HashSet
Problem Statement:
Write a Java program that accepts an integer array of size N and removes duplicate elements using HashSet. Display the unique elements.
Input:
N = 8
Array = 10 20 30 20 40 10 50 30
Output:
Unique Elements = 10 20 30 40 50
Explanation:
Use HashSet to automatically remove duplicates and print elements.

 */

package org.collec;
import java.util.*;
public class RemovDuplicate {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int arr[]= new int[n];
		System.out.println("Enter the elements");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		HashSet <Integer> set=new HashSet<>();
		
		for(int num:arr)
		{
			set.add(num);
		}
		
		System.out.println("unique elements are :");
		
		for(int num:set)
		{
			System.out.println(num);
		}

	}

}
