package Collection;

public class Task8 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int count = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                count++;
            }
        }

        System.out.println("Total pairs = " + count);
    }
}


