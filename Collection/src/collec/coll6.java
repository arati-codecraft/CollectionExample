/*
 * Q6. Write a java program to Check whether a given number exists in an ArrayList.
Explanation:
 You learn:
Linear search logic
Use of flag variable
Comparison using loop

 */
package collec;
import java.util.*;

public class coll6 {

	public static void main(String[] args) 
	{
	    Scanner sc=new Scanner(System.in);
		ArrayList <Integer> al=new ArrayList();
		
        al.add(22);
        al.add(34);
        al.add(27);
        al.add(56);
        al.add(99);
        al.add(23);
        
        for(int i=0;i<al.size();i++)
        {
        	System.out.print(al.get(i)+" \n");
        }
        
        System.out.println("Enter the key you want to search");
        int sk=sc.nextInt();
        boolean flag=false;
        for(int i=0;i<al.size();i++)
        {
        	if(al.get(i)==sk)
        	{
        		flag=true;
        		break;
        	}
        	
        }
        if(flag)
        {
        	System.out.println("Element is found");
        }
        else 
        {
        	System.out.println("Element is notfound");
        }
	}

}
