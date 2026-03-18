/*
 * Q7. Write a java program to remove all elements from Vector.
Input :- 10 20 30		Output:- Vector after clear: [ ]

 */
package vector;
import java.util.*;

public class Vector7 
{

	public static void main(String[] args)
	{
		Vector <Integer> v=new Vector <>();
		
		v.add(10);
		v.add(20);
		v.add(30);
		
		System.out.println("vector before removing elements"+v);
        v.removeAll(v);
        
        System.out.println("vector after removing elements"+v);
	}

}
