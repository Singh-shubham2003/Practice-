package LinkedList;

import java.util.*;

public class NumberOperations {
    public static void main(String[] args) {

        // Step 1: Store 10 numbers
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(25);
        list.add(4);
        list.add(17);
        list.add(8);
        list.add(33);
        list.add(2);
        list.add(19);
        list.add(40);
        list.add(7);

        // Step 2: Remove all even numbers
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) % 2 == 0) {
                list.remove(i);
                i--;  // important: move index back after removal
            }
        }

        // Step 3: Find maximum and minimum
        int max = list.get(0);
        int min = list.get(0);

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) > max) {
                max = list.get(i);
            }
            if (list.get(i) < min) {
                min = list.get(i);
            }
        }

        // Step 4: Sort in descending order (no inbuilt sort)
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i) < list.get(j)) {
                    int temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }

        // Step 5: Display final result
        System.out.println("Final List (Odd numbers, Descending): " + list);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}

