/*
 * 3. Find First Non-Repeating Element using LinkedHashMap
Problem Statement:
Find first non-repeating element in an array using LinkedHashMap.
Input:
Array = 4 5 1 2 1 2 4
Output:
First Non-Repeating = 5
Explanation:
Store frequency in LinkedHashMap to maintain insertion order.

 */
package org.collec;
import java.util.*;
public class NonRepEle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask size
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Take array input
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // LinkedHashMap to store frequency
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        // Count frequency
        for (int num : arr) {

            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }

        // Find first non-repeating
        int result = -1;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                result = entry.getKey();
                break;
            }
        }

        // Print result
        if (result != -1) {
            System.out.println("First Non-Repeating Element = " + result);
        } else {
            System.out.println("No Non-Repeating Element Found");
        }

        sc.close();
    }
}
