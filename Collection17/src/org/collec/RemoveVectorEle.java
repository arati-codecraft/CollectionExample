/*
 * 10. Remove Element from Vector
Problem Statement:
Write a program to remove a given element from Vector.
Input:
Vector = [10,20,30,40]
Remove = 30
Output:
Updated Vector = [10,20,40]
Explanation:
Use vector.remove(Integer.valueOf(30)).

 */
package org.collec;
import java.util.*;
public class RemoveVectorEle {

	public static void main(String[] args)
	{
		 Scanner sc = new Scanner(System.in);
	        Vector<Integer> v = new Vector<>();

	        System.out.print("Enter size: ");
	        int n = sc.nextInt();

	        System.out.println("Enter elements:");
	        for (int i = 0; i < n; i++) {
	            v.add(sc.nextInt());
	        }

	        System.out.print("Enter element to remove: ");
	        int x = sc.nextInt();

	        v.remove(Integer.valueOf(x));

	        System.out.println("Updated Vector = " + v);
	}

}
