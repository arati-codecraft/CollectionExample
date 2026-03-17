/*
Q3. Write a program to find the maximum value from an integer ArrayList.
Explanation:
 You will learn:
How to compare elements
Store maximum value manually
Logical thinking without built-in methods
*/
package collec;
import java.util.*;
public class Coll3 
{

	public static void main(String[] args) 
	{
		ArrayList <Integer> al =new ArrayList();
		
		al.add(30);
		al.add(20);
		al.add(50);
		al.add(38);
		al.add(88);
		al.add(91);
		
		int max=0;
		
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)>max)
			{
				max=al.get(i);
			}
		}
		System.out.println(max);
	}

}
