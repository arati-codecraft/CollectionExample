/*
 * Q8. Write a java program to insert an element at a specific position in Vector.
Input :- 1 2 4		Insert 3 at index 2
Output :- [1, 2, 3, 4]

 */
package vector;
import java.util.*;
public class Vector8 {

	public static void main(String[] args)
	{
		
     Vector <Integer> v=new  Vector<>();
     
     v.add(1);
     v.add(2);
     v.add(4);
     
     System.out.println(v);
     
     v.add(2, 3);
     
     System.out.println("Array after intersion :"+v);
     	}

}
