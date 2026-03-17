/*Q13. Write a java program to Insert a number at a given index in an ArrayList.

	Explanation
Use add(index, element) method.
Shifts elements to the right.
*/
package collec;
import java.util.*;

public class Collec23 {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> al=new ArrayList();
		
		System.out.println("Enter the number of elements ");
		int n=sc.nextInt();
		
		System.out.println("Enter the elements ");
		for(int i=0;i<n;i++)
		{
			al.add(sc.nextInt());
		}
		
		System.out.println("Enter the index wher to add number");
		int i=sc.nextInt();
		
		System.out.println("Enter the element");
		int num=sc.nextInt();
		
		al.add(i,num);
		
		System.out.println(al);
	}

}
