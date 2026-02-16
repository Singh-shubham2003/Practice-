package LinkedList;

import java.util.LinkedList;

public class TaskB {
    public static void main(String[] args) {

        // Create LinkedList for hospital queue
        LinkedList<String> queue = new LinkedList<>();

        // Add 5 patients
        queue.add("Patient1");
        queue.add("Patient2");
        queue.add("Patient3");
        queue.add("Patient4");
        queue.add("Patient5");

        // Add emergency patient at first position
        queue.addFirst("EmergencyPatient");

        // Remove 2 patients after treatment
        queue.removeFirst();  // EmergencyPatient treated
        queue.removeFirst();  // Next patient treated

        // Display current queue
        System.out.println("Current Hospital Queue: " + queue);
    }
}

