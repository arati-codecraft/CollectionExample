/*
 * 25. Count Words Frequency in String using HashMap
Problem Statement:
Count frequency of words in a given string.
Input:
"java is easy java is powerful"
Output:
java = 2
is = 2
easy = 1
powerful = 1
Explanation:
Split string → store words in HashMap → count frequency.

 */
package org.collec;
import java.util.*;
public class CntWordFrequency {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Enter the String ");
		String s=sc.nextLine();
		
		s=s.toLowerCase();
		String wrd[]=s.split(" ");
		
		HashMap<String,Integer> map=new HashMap<>();
		
		 for (String word : wrd) {

	            if (map.containsKey(word)) {
	                map.put(word, map.get(word) + 1);
	            } else {
	                map.put(word, 1);
	            }
	        }

	       
	        System.out.println("\nWord Frequency:");

	        for (Map.Entry<String, Integer> entry : map.entrySet()) {
	            System.out.println(entry.getKey() + " = " + entry.getValue());
	        }


	}

}
