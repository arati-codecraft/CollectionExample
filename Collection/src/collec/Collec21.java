package collec;
import java.util.*;
public class Collec21 {

	public static void main(String[] args) {
	
       ArrayList<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(9);
        list.add(11);

        int primeCount = 0;

        for (int i = 0; i < list.size(); i++) {
            int num = list.get(i);
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            } else {
                for (int j = 2; j < num; j++) {
                    if (num % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                primeCount++;
            }
        }

        System.out.println("Number of prime numbers: " + primeCount);
    }
}
