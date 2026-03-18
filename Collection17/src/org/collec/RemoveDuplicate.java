/*
 * 16. Remove Duplicates from ArrayList using Set
Problem Statement:
Remove duplicate elements from ArrayList.
Input:
[10,20,10,30,20]
Output:
[10,20,30]
Explanation:
Convert list into LinkedHashSet to preserve order.

 */
package org.collec;
import java.util.*;
public class RemoveDuplicate {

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

        LinkedHashSet<Integer> set = new LinkedHashSet<>(list);

        ArrayList<Integer> result = new ArrayList<>(set);

        System.out.println("After Removing Duplicates = " + result);

	}

}
