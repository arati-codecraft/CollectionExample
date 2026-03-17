/*Q14. Write a java program to find the second largest number in an ArrayList.

Explanation
largest
secondLargest
 Update accordingly during traversal.
*/

package collec;
import java.util.*;

public class Collec24 {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> al=new ArrayList();
		System.out.println("Enter the number of element present");
		int n=sc.nextInt();
		
		System.out.println("Enter the elements to the array");
		for(int i=0;i<n;i++)
		{
			al.add(sc.nextInt());
		}
		
		int lar=al.get(0);
		int seclar=al.get(0);
		
		for(int i=0;i<n;i++)
		{
			int num=al.get(i);
			if(num>lar)
			{
				seclar=lar;
				lar=num;
			}
			else if(num>seclar && num!=lar)
			{
				seclar=num;
			}
		}
		System.out.println("Second largest element "+seclar);
	}

}
