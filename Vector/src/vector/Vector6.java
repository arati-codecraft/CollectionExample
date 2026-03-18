/*
 * Q6. Write a java program to search a given element in Vector.
Input :- Elements: 5 10 15	Search: 10 
Output :- Element found


 */
package vector;
import java.util.*;

public class Vector6 {

	public static void main(String[] args) 
	{
		Vector <Integer> v=new Vector<>();
		Scanner sc=new Scanner (System.in);
		v.add(5);
		v.add(10);
		v.add(15);
		System.out.println("Enter the element to search from vector "+v);
		int e=sc.nextInt();
		if(v.contains(e))
		{
			System.out.println("Element found");
		}
		else 
		{
			System.out.println("Element not found");
		}

	}

}
