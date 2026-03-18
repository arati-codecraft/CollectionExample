/*
 * Q5. Write a java program to check if a Vector is empty.
Input :- No Values                 Output :- Vector is empty

 */
package vector;
import java.util.*;
public class Vector5 {

	public static void main(String[] args)
	{
		Vector<Integer> v=new Vector<>();
		 v.add(1);
	    if(v.isEmpty())
	    {
	    	System.out.println("vector is empty");
	    }
	    else
	    {
	    	System.out.println("vector is Not empty");
	    }
	}

}
