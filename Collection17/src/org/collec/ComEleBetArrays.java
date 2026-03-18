/*
 * 8. Find Common Elements between Two Arrays using Set
Problem Statement:
Write a program to find common elements between two arrays using HashSet.
Input:
Array1 = 1 2 3 4 5
Array2 = 3 4 5 6 7
Output:
Common Elements = 3 4 5
Explanation:
Add first array to set → check second array elements.

 */

package org.collec;
import java.util.*;
public class ComEleBetArrays {

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of arrray");
		int s=sc.nextInt();
		int arr1[]=new int[s];
		int arr2[]=new int[s];
		System.out.println("Enter the elements of array1");
		
		for(int i=0;i<arr1.length;i++)
		{
			arr1[i]=sc.nextInt();
		
		}
		System.out.println("Enter the elements of array2");
		for(int i=0;i<arr2.length;i++)
		{
			
			arr2[i]=sc.nextInt();
		}
		
		HashSet <Integer>set =new HashSet<>();
		
		for(int num:arr1)
		{
			set.add(num);
		}
		System.out.println("common elements");
		for(int num:arr2)
		{
			if(set.contains(num))
			{
				System.out.println(num);
			}
		}
	}

}
