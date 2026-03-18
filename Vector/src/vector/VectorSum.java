/*
 * Q10.Write a Java program to store integer elements in a Vector and calculate the sum of all elements.
Input :- 10 20 30 40
Output :- Sum of Vector elements: 100

 */
package vector;
import java.util.*;
public class VectorSum 
{
	public static void main (String args[])
	{
		Vector <Integer> v=new Vector<>();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
//		v.add(50);
		System.out.println(v);
		int sum=0;
		for(int num:v)
		{
			sum+=num;
		}
		
		System.out.print(sum);
	}

}
