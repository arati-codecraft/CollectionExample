package org.collec;

import java.util.ArrayList;
import java.util.Scanner;

public class CompareArray {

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
		
       ArrayList <Integer> al1=new ArrayList<>();
       ArrayList <Integer> al2=new ArrayList<>();
       
       for(int i = 0; i < s; i++)
       {
           al1.add(arr1[i]);
           al2.add(arr2[i]);
       }
       
       if(al1.equals(al2))
       {
    	   System.out.println("lists are equal");
       }
       else 
       {
    	   System.out.println("lists are not equal");
       }
	}

}
