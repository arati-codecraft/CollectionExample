/*
 * 2. Store Even Numbers in ArrayList
Problem Statement:
Write a Java program that stores only even numbers from an array into an ArrayList.
Input:
Array = 11 22 33 44 55 66
Output:
Even Numbers List = [22, 44, 66]
Explanation:
Traverse array → check arr[i] % 2 == 0 → add into ArrayList.

 */
package org.collec;
import java.util.*;
public class EvenNum {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of an array");
		int s=sc.nextInt();
		
		int []arr=new int[s];
		
		System.out.println("Enter the elements ");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		ArrayList <Integer> al=new ArrayList<>();
		System.out.println("Even numbers");
		for(int num:arr)
		{
			al.add(num);
			if(num%2==0)
			{
				System.out.print(num+" ");
			}
		}

	}

}
