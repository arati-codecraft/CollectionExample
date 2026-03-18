/*
 * 21. Remove All Elements from ArrayList
Problem Statement:
Clear all elements from ArrayList.
Input:
[1,2,3,4]
Output:
[]
Explanation:
Use clear() method.

 */
package org.collec;
import java.util.*;
public class ClearAllEle {

	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

       
        System.out.println("Before Clear: " + list);

        
        list.clear();

        
        System.out.println("After Clear: " + list);
	}

}
