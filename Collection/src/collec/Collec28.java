/*
 * Q18. Write a java program to Rotate the elements of an ArrayList left by K positions.

Explanation
Remove first element and add it at the end.
Repeat K times.
Input	:- Array: [1, 2, 3, 4, 5]	 K = 2
Output :- [3, 4, 5, 1, 2]


 */
package collec;
import java.util.*;

public class Collec28 {

	public static void main(String[] args) 
	{
		ArrayList <Integer> al=new ArrayList();
		
		al.add(1);
		al.add(2);
		al.add(3);
		al.add(4);
		al.add(5);
		al.add(6);
		
		int k=2;
		
		for(int i=0;i<k;i++)
		{
			int first=al.remove(0);
			al.add(first);
		}
       System.out.println(al);
	}

}
