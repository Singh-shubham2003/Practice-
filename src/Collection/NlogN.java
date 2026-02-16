package Collection;

import java.util.Arrays;

public class NlogN {
    public static void main(String[] args) {
        int[] arr={5,3,1,4,2};
        Arrays.sort(arr);
        for(int x:arr){
            System.out.print(x+" ");
        }
    }
}
