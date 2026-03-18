/*
 * Q9. Write a java program to copy elements from one Vector to another.
Input :- Vector1: 5 10 15
Output :- Vector2: [5, 10, 15]

 */
package vector;
import java.util.*;
public class VectorCopy10 {

	public static void main(String[] args) 
	{
		
     Vector<Integer> v=new Vector<>();
     
     v.add(1);
     v.add(5);
     v.add(10);
     v.add(20);
     v.add(15);
     
     Vector <Integer> v2=new Vector<>();
     System.out.println("array1"+v);
     for(int num:v)
     {
    	 v2.add(num);
     }
     
     System.out.println("array2"+v2);
	}

}
