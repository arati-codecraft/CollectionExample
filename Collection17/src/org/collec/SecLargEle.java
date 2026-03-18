
// 19. Find Second Largest Element using ArrayList
//Problem Statement:
//Find second largest number from an ArrayList.
//Input:
//[10, 50, 20, 80, 40]
//Output:
//Second Largest = 50
//Explanation:
//Sort list → access size()-2.
package org.collec;
import java.util.*;

public class SecLargEle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        Collections.sort(list);   // Sort the list

        System.out.println("Second Largest = " + list.get(n - 2));
    }
}
