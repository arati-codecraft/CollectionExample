/*
 * 3. Count Frequency of Each Element using HashMap
Problem Statement:
Write a Java program to count frequency of each element in an integer array using HashMap.
Input:
Array = 1 2 3 2 4 1 5 2
Output:
1 = 2
2 = 3
3 = 1
4 = 1
5 = 1
Explanation:
Use map.put(key, map.getOrDefault(key,0)+1).

 */
package org.collec;
import java.util.*;
public class FrequencyCount {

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
		
		HashMap<Integer,Integer> hm=new HashMap<>();
		
		for(int num:arr)
		{
			hm.put(num, hm.getOrDefault(num,0)+1);
		}
		System.out.println(hm);
	}

}
