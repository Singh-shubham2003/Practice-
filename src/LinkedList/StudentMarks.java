package LinkedList;

import java.util.*;

public class StudentMarks {
    public static void main(String[] args) {

        // Step 1: Create a list to store marks
        ArrayList<Integer> marks = new ArrayList<>();

        // Step 2: Add 5 student marks
        marks.add(78);
        marks.add(65);
        marks.add(90);
        marks.add(55);
        marks.add(88);

        // Step 3: Insert a mark at index 2
        marks.add(2, 72);   // index starts from 0

        // Step 4: Remove the lowest mark (without using inbuilt sort)
        int min = marks.get(0);

        for (int i = 1; i < marks.size(); i++) {
            if (marks.get(i) < min) {
                min = marks.get(i);
            }
        }

        // Remove the lowest mark
        marks.remove(Integer.valueOf(min));

        // Step 5: Display final list
        System.out.println("Final marks list: " + marks);
    }
}

