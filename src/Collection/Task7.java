package Collection;
import java.util.*;

public class Task7 {
    public static void main(String[] args) {
        int[] arr = {5, 12, 3, 21, 8};
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum element = " + max);
    }

}
