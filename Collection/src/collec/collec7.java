/*
 * Q7. Write a java program to Remove all even numbers from an integer ArrayList.
Explanation:
 This teaches:
Removing elements using remove(index)
Handling shifting of elements after removal
Reverse loop concept

 */
package collec;
import java.util.*;

public class collec7 {

    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(33);
        al.add(43);
        al.add(56);
        al.add(20);
        al.add(12);
        al.add(49);
        al.add(22);
        
        
        Iterator <Integer> itr= al.iterator();
        
        while(itr.hasNext())
        {
        	if((int)(itr.next())%2==0)
        	{
        		itr.remove();
        	}
        }
        System.out.println("ArrayList after removing even numbers:");
        System.out.println(al);
    }
}
