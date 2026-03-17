/*Q5. Store numbers in an ArrayList and count how many are even and how many are odd.
Explanation:
 This helps practice:
Modulus operator %
Condition-based counting
Iteration over collections
*/
package collec;
import java.util.*;
public class Colle5 {

	public static void main(String[] args) 
	{
		ArrayList <Integer> al=new ArrayList();
		
		al.add(22);
		al.add(23);
		al.add(28);
		al.add(50);
		al.add(21);
		al.add(29);
		
		int ec=0;
		int oc= 0;
		
		for(int i=0;i<al.size();i++)
		{
			if(al.get(i)%2==0)
			{
				ec++;
			}
			else
			{
				oc++;
			}
		}
		System.out.println("even number count " + ec);
		System.out.println("odd number count " + oc);
	}

}
