package Array;

public class DuplicateElement {
    public static void main(String[] args) {
        int[] arr = {1,1,1,1,2,2,2, 4, 5, 1, 6, 1};

        System.out.println("Duplicate elements:");

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == -1) continue;  // skip marked elements

            boolean isDuplicate = false;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    arr[j] = -1; // mark as visited
                }
            }

            if (isDuplicate) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

