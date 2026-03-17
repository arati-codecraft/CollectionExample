/*
 * Q20. Given an ArrayList where every element occurs even number of times except one, find that element.

Input :- [2, 3, 5, 4, 5, 2, 4, 3, 5]
Output :- 5


 */
package collec;
import java.util.*;
public class Collec20 {

	public static void main(String[] args) {
		ArrayList <Integer> al=new ArrayList();
		
		al.add(2);
		al.add(3);
		al.add(5);
		al.add(4);
		al.add(5);
		al.add(2);
		al.add(4);
		al.add(3);
		al.add(5);
		
		for(int i=0;i<al.size();i++)
		{   int count=0;
			for(int j=0;j<al.size();j++)
			{
				if(al.get(i).equals(al.get(j)))
				{
					count++;
				}
			}
			if(count%2!=0)
			{
				System.out.print("number that occurs odd number of times is  "+al.get(i)+" occurse "+count+" times");
				break;
			}
		}
		
		
	}

}


