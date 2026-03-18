/*
 * 14. Merge Two ArrayLists
Problem Statement:
Merge two ArrayList<Integer> into one list.
Input:
List1 = [1,2]
List2 = [3,4]
Output:
Merged List = [1,2,3,4]
Explanation:
Use list1.addAll(list2).

 */
package org.collec;
import java.util.*;
public class MergeArray {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of arrray");
		int s=sc.nextInt();
		int arr1[]=new int[s];
		int arr2[]=new int[s];
		System.out.println("Enter the elements of array1");
		
		 ArrayList <Integer> al1=new ArrayList<>();
	       
		for(int i=0;i<arr1.length;i++)
		{
			al1.add(sc.nextInt());
		
		}
	
       
       ArrayList <Integer> al2=new ArrayList<>();
       System.out.println("Enter the elements of array2");
		for(int i=0;i<arr2.length;i++)
		{
			
			al2.add(sc.nextInt());
		}
       
       al1.addAll(al2);
       System.out.println("Merged List = " + al1);
	}

}
