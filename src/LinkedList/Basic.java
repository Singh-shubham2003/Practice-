package LinkedList;

import java.util.LinkedList;
import java.util.List;

public class Basic {
    public static List<String> execute() {

        // Creating LinkedList object
        LinkedList<String> list = new LinkedList<>();

        // Adding elements
        list.add("A");
        list.addFirst("Start");  // Insert at beginning → O(1)
        list.addLast("End");     // Insert at end → O(1)

        // Removing elements
        list.removeFirst();      // Remove first element
        list.removeLast();       // Remove last element

        return list;
    }

    public static void main(String[] args) {
        List<String> result = execute();

        // Print the result
        System.out.println(result);
    }
}
