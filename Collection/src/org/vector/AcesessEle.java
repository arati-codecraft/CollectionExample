package org.vector;
import java.util.*;
public class AcesessEle {

	public static void main(String[] args) 
	{
		Vector <Integer> vc= new Vector<>();
        vc.add(11);
        vc.add(12);
        vc.add(13);
        vc.add(14);
        vc.add(15);
        
        Iterator itr=vc.iterator();
        
        while(itr.hasNext())
        {
        	System.out.println(itr.next()+" ");
        }
	}

}
