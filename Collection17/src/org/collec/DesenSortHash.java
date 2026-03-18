/*
 * 1. Sort HashMap by Values (Descending)
Problem Statement:
Write a Java program to sort a HashMap<String, Integer> by values in descending order.
Input:
A = 50
B = 80
C = 30
D = 90
Output:
D = 90
B = 80
A = 50
C = 30
Explanation:
Convert entrySet() into List, use custom Comparator to sort by values.

 */
package org.collec;
import java.util.*;

public class DesenSortHash {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create HashMap
        HashMap<String, Integer> map = new HashMap<>();

        // Take input
        System.out.print("Enter number of entries: ");
        int n = sc.nextInt();

        System.out.println("Enter key and value:");

        for (int i = 0; i < n; i++) {
            String key = sc.next();
            int value = sc.nextInt();
            map.put(key, value);
        }

        
        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(map.entrySet());

       
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {

            @Override
            public int compare(Map.Entry<String, Integer> e1,
                               Map.Entry<String, Integer> e2) {

                return e2.getValue().compareTo(e1.getValue());
            }
        });

     
        System.out.println("\nSorted Map (By Values - Descending):");

        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        sc.close();
    }
}