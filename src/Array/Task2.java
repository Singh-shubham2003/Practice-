package Array;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[20];
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Insert element
        System.out.print("Enter position to insert: ");
        int pos = sc.nextInt();
        System.out.print("Enter element to insert: ");
        int value = sc.nextInt();

        for (int i = n; i >= pos; i--) {
            arr[i] = arr[i - 1];
        }
        arr[pos - 1] = value;
        // Increase the size by 1
        n++;

        // Delete element
        System.out.print("Enter position to delete: ");
        int delPos = sc.nextInt();

        for (int i = delPos - 1; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        // Decrease the size
        n--;

        // Display updated array
        System.out.println("Updated array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
