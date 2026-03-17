/*
 * Q9. Write a java program to Copy all elements from one integer ArrayList to another.
Explanation:
 This practices:
Working with multiple ArrayList objects
Element-by-element copying

 */
package collec;
import java.util.*;
public class Collec9 {

	public static void main(String[] args) 
	{
		ArrayList <Integer> al=new ArrayList();
        ArrayList <Integer> Al=new ArrayList();
        
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        
		
		for(int i=0;i<al.size();i++)
		{
		    Al.add(al.get(i));
		}
		System.out.println("original list "+al);
		System.out.println("copied list "+Al);
	}

}
