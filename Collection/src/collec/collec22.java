package collec;

import java.util.ArrayList;
import java.util.Iterator;

public class collec22 {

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
        	if((int)(itr.next())%2!=0)
        	{
        		itr.remove();
        	}
        }
        System.out.println("ArrayList after removing odd numbers:");
        System.out.println(al);
    }
}
