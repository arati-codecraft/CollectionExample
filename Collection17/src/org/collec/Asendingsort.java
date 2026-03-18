package org.collec;
import java.util.*;
public class Asendingsort {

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
		ArrayList <Integer> al=new ArrayList<>();
		
		for(int num:arr)
		{
			al.add(num);
		}
        System.out.println("Original List: " + al);


		Collections.sort(al);
		System.out.println("Sorted List (Ascending): " + al);


	}

}
