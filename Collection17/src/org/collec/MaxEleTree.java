/*
 * 5. Find Top 3 Maximum Numbers using TreeSet
Problem Statement:
Given an array, find top 3 maximum numbers using TreeSet.
Input:
10 50 20 80 40 90 60
Output:
Top 3 = 90 80 60

Explanation:
Store in TreeSet, use descending order, fetch first 3 elements.
`
 */
package org.collec;

import java.util.*;

public class MaxEleTree {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeSet<Integer> set = new TreeSet<>();

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        NavigableSet<Integer> descSet = set.descendingSet();

        System.out.print("Top 3 = ");

        int count = 0;

        for (int num : descSet) {
            System.out.print(num + " ");
            count++;

            if (count == 3) {
                break;
            }
        }

        sc.close();
    }
}