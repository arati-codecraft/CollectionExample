/*
 * 6. Detect Duplicate Elements using Set
Problem Statement:
Print all duplicate elements from an array.
Input:
1 2 3 2 4 5 1 6
Output:
Duplicates = 1 2
Explanation:
Use one set for tracking, another for duplicates.

 */
package org.collec;
import java.util.*;
public class DuplicateEleSet {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of elements");
		int n=sc.nextInt();
		int ar[]=new int[n];
		System.out.println("Enter the elements");
        
		
		 Set<Integer> uniqueSet = new HashSet<>();
	        Set<Integer> duplicateSet = new HashSet<>();

	        for (int i = 0; i < n; i++) {

	            int num = sc.nextInt();

	            if (!uniqueSet.add(num)) {
	                duplicateSet.add(num);
	            }
	        }

	        System.out.print("Duplicates = ");

	        if (duplicateSet.isEmpty()) {
	            System.out.println("No duplicates found");
	        } else {
	            for (int num : duplicateSet) {
	                System.out.print(num + " ");
	            }
	        }

	}

}
