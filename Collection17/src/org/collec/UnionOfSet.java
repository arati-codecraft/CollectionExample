
/*
 * 22. Find Union of Two Sets
Problem Statement:
Find union of two HashSet.
Input:
Set1 = [1,2,3]
Set2 = [3,4,5]
Output:
Union = [1,2,3,4,5]
Explanation:
Use addAll()

 */
package org.collec;
import java.util.*;
public class UnionOfSet {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Size of set1");
		int s1=sc.nextInt();
		HashSet<Integer> set1=new HashSet<>();
		
		for(int i=0;i<s1;i++)
		{
			set1.add(sc.nextInt());
		}
		System.out.println("Enter the Size of set2");
		int s2=sc.nextInt();
		HashSet<Integer> set2=new HashSet<>();
		for(int i=0;i<s2;i++)
		{
			set2.add(sc.nextInt());
		}
		
		HashSet<Integer> union=new HashSet<>(set1);
		union.addAll(set2);
		
		System.out.println("set1"+set1);
		System.out.println("set2"+set2);
		System.out.println("union"+union);
		
	}

}
