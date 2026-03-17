/*
 * Q15. Write a java program to check whether elements of an ArrayList form a palindrome.
	Explanation
Compare elements from start and end using two pointers.
If mismatch → not palindrome.

 */
package collec;
import java.util.*;
public class Collec25 {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		ArrayList <Integer> al=new ArrayList();
		System.out.println("Enter the number of element present");
		int n=sc.nextInt();
		
		System.out.println("Enter the elements to the array");
		for(int i=0;i<n;i++)
		{
			al.add(sc.nextInt());
		}
		

        int i = 0;
        int j = al.size() - 1;
        boolean flag = true;

        while (i < j) {
            if (al.get(i)!=(al.get(j))) {
                flag = false;
                break;
            }
            i++;
            j--;
        }

        if (flag)
            System.out.println("ArrayList is Palindrome");
        else
            System.out.println("ArrayList is NOT Palindrome");
    }
}