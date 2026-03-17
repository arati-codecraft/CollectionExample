package collec;
import java.util.*;

public class collec4 {
    public static void main(String args[]) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(33);
        al.add(50);
        al.add(22);
        al.add(1);
        al.add(4);

        // Initialize min with first element
        int min = al.get(0);

        // Display elements
        for (int i = 0; i < al.size(); i++) {
            System.out.print(al.get(i) + " ");
        }

        // Find minimum element
        for (int i = 1; i < al.size(); i++) {
            if (al.get(i) < min) {
                min = al.get(i);
            }
        }

        System.out.println("\nMinimum element is " + min);
    }
}
