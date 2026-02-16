package Collection;

public class Task9 {
    public static void main(String[] args) {
        int n = 32;

        while (n > 1 && n % 2 == 0) {
            n = n / 2;
        }

        if (n == 1) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a power of 2");
        }
    }
}
