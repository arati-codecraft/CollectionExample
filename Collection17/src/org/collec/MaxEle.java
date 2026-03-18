/*
 * 13. Find Maximum Value in ArrayList
Problem Statement:
Find maximum value stored in an ArrayList.
Input:
[10, 50, 20, 80, 40]
Output:
Maximum = 80
Explanation:
Use Collections.max().

 */
package org.collec;
import java.util.*;
public class MaxEle {

	public static void main(String[] args) 
	{
Scanner sc=new Scanner (System.in);
        
		ArrayList <Integer> al=new ArrayList<>();
		
		System.out.println("Enter the size");
		int s=sc.nextInt();
		
		System.out.println("Enter the Elements");
		
		for(int i=0;i<s;i++)
		{
			al.add(sc.nextInt());
		}
		System.out.println("array element"+al);
	    int max=Collections.max(al);
	    
	    System.out.println("maximum element "+max);
	}

}
