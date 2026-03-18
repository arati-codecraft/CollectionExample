
/*
 * 18. Convert Set to Array
Problem Statement:
Convert a HashSet into an integer array.
Input:
Set = [10,20,30]
Output:
Array = 10 20 30
Explanation:
Use toArray().

 */
package org.collec;
import java.util.*;
public class SetToArray {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        Integer[] arr = set.toArray(new Integer[0]);

        System.out.print("Array = ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
	}

}
