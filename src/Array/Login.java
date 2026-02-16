package Array;

public class Login {
    public static void main(String[] args) {
        int[] logins = {120, 150, 90, 200, 170};

        int maxLogins = logins[0];
        int maxDay = 1;
        int sum = 0;

        // Find maximum logins and total sum
        for (int i = 0; i < logins.length; i++) {
            sum = sum + logins[i];

            if (logins[i] > maxLogins) {
                maxLogins = logins[i];
                maxDay = i + 1;
            }
        }

        // Calculate average
        int average = sum / logins.length;

        // Output results
        System.out.println("Day with maximum logins: Day " + maxDay);
        System.out.println("Average logins: " + average);

        System.out.println("Days with logins above average:");
        for (int i = 0; i < logins.length; i++) {
            if (logins[i] > average) {
                System.out.println("Day " + (i + 1));
            }
        }
    }
}
