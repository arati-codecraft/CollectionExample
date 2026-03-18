/*
 * 17. Count Total Elements in Vector
Problem Statement:
Find total number of elements in Vector.
Input:
[5,10,15,20]

Output:
Size = 4
Explanation:
Use vector.size().

 */
package org.collec;
import java.util.*;
public class CountEleInVec {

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

        System.out.println("Vector = " + v);
        System.out.println("Size = " + v.size());
	}

}
