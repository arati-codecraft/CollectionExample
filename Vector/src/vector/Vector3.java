/*Q3. Write a java program to access and print each element of Vector using index.
Input :- 100 200 300		Output :- 100 200 300
*/
package vector;
import java.util.*;

public class Vector3 {

	public static void main(String[] args) 
	{
		Vector<Integer> v=new Vector<>();
        
		v.add(100);
		v.add(200);
		v.add(300);
		
		for(int i=0;i<v.size();i++)
		{
			System.out.println(v.get(i));
		}
	}

}
