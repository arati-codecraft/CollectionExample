/*Q17. Find the element that appears more than n/2 times in an ArrayList.
Explanation
Count frequency of each element.
If frequency > size/2 → majority element.

Input :- [2, 2, 1, 2, 3, 2, 2]
Output :- 2
*/
package collec;
import java.util.*;

public class Collec27 {

	public static void main(String[] args) {
     ArrayList <Integer> al=new ArrayList();
     
     al.add(3);
     al.add(2);
     al.add(1);
     al.add(3);
     al.add(3);
     al.add(2);
     al.add(3);
     al.add(3);
     
     int major=-1;
     
     
     for(int i=0;i<al.size();i++)
     {
    	 int c=0;
    	 for(int j=0;j<al.size();j++)
    	 {
    		 if(al.get(i)==al.get(j))
    		 {
    			 c++;
    		 }
    	 }
    	 if(c>al.size()/2)
    	 {
    		 major=al.get(i);
    		 break;
    		 
    	 }
    	 
     }
     if(major !=-1)
     {
    	 System.out.println("majority elemnt is "+major);
     }
     else 
     {
    	 System.out.println("there is no majority elemnt");
     }

	}

}
