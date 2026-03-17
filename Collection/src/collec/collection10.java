/*Q10. Write a java program to Identify and display duplicate numbers in an integer ArrayList.
Explanation:
 This helps you understand:
Nested loops
Comparison logic
Handling repeated values
*/
package collec;
import java.util.*;
public class collection10 {

	public static void main(String[] args) 
	{
       
		ArrayList <Integer> list =new ArrayList();
		
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(30);
		list.add(20);
		list.add(10);
		
		System.out.print("Original  "+ list);
        System.out.println();
        System.out.println("Duplicate");
         
        for(int i=0;i<list.size();i++) 
        {
        	boolean flag=false;
        	int val=list.get(i);
        	
        	if(val!=0)
        	{
        		for(int j=list.indexOf(val)+1;j<list.size();j++)
        		{
        			if(val==list.get(j)) 
        			{
        				list.set(j,0);
        				flag=true;
        			}
        		}
        		if(flag) 
        		{
        			System.out.print(val + " ");
        		}
        	}
        }
	}
}
	