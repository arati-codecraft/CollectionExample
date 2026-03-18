/*
 * 2. Group Even and Odd Numbers using Map
Problem Statement:
Given an integer array, group even and odd numbers into a Map<String, List<Integer>>.
Input:
Array = 1 2 3 4 5 6
Output:
Even = [2,4,6]
Odd = [1,3,5]
Explanation:
Create Map with keys "Even" and "Odd" and store numbers accordingly.

 */
package org.collec;
import java.util.*;
public class EvenOddNum {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size of number");
		int s=sc.nextInt();
		
		int arr[]=new int[s];
		System.out.println("Enter the element ");
		for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }
		
		Map<String,List<Integer>> map=new HashMap<>();
		List<Integer> evenList=new ArrayList();
		List<Integer> oddList=new ArrayList();
		
		for(int num :arr)
		{
			if (num%2==0)
			{
				evenList.add(num);
			}
			else
			{
				oddList.add(num);
			}
		}
		
		map.put("Even", evenList);
		map.put("Odd", oddList);
		
		System.out.println("Even="+map.get("Even"));
		System.out.println("odd"+map.get("Odd"));
	}

}
