/*
 * Q4. Write a java program to remove a specific element from Vector.
Input :- 10 20 30	Remove index: 1	Output :- Vector after removal: [10, 30]

 */
package vector;
import java.util.*;
public class Vector4 {

	public static void main(String[] args) 
	{
		
       Vector<Integer> v=new Vector();
       
       v.add(10);
       v.add(20);
       v.add(30);
       
       System.out.println("vector before removal "+v);
       v.remove(1);
       System.out.println("vector after removal "+v);
	}

}
