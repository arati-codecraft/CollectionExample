package collec;
import java.util.*;

public class Practicecoll {

    public static void main(String args[]) {

        ArrayList<Integer> al = new ArrayList<>();

        
       
        
        al.add(2);
        al.add(3);
        al.add(5);
        al.add(4);
        al.add(5);
        al.add(2);
        al.add(4);
        al.add(3);
        al.add(5);

        int result = 0;

        for (int num : al) {
            result = result ^ num;
        }

        System.out.println("Element with odd occurrence: " + result);
    }
}