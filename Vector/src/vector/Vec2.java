/*
 * Q2. Write a program to find the number of elements in a Vector.
Input :- 5  25  15                    Output :- Size of Vector: 3

 */
package vector;
import java.util.*;

public class Vec2 {
    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>();

        v.add(5);
        v.add(25);
        v.add(15);

        System.out.println("Size of Vector: " + v.size());
    }
}
 