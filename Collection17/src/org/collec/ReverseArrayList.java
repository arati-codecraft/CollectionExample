/*
 * Reverse elements of an ArrayList.
Input:
[1,2,3,4]
Output:
[4,3,2,1]
Explanation:
Use Collections.reverse().

 */
package org.collec;
import java.util.*;
public class ReverseArrayList {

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
		System.out.println("list before reverse"+al);
		Collections.reverse(al);
		System.out.println("list After reverse"+al);
	}

}
