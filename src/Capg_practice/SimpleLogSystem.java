package Capg_practice;

import java.util.*;

class LogEntry {
    int logId;
    String accountNumber;
    String actionType;

    LogEntry(int logId, String accountNumber, String actionType) {
        this.logId = logId;
        this.accountNumber = accountNumber;
        this.actionType = actionType;
    }

    public String toString() {
        return "LogID=" + logId +
                ", Account=" + accountNumber +
                ", Action=" + actionType;
    }
}

public class SimpleLogSystem {

    static int counter = 1;
    static ArrayList<LogEntry> logs = new ArrayList<>();

    // Add Log
    static void addLog(String acc, String action) {
        logs.add(new LogEntry(counter++, acc, action));
        System.out.println("Log added!");
    }

    // Search by Action
    static void searchByAction(String action) {
        for (LogEntry log : logs) {
            if (log.actionType.equalsIgnoreCase(action)) {
                System.out.println(log);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 Add Log");
            System.out.println("2 Search by Action");
            System.out.println("3 Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Account: ");
                String acc = sc.next();

                System.out.print("Action: ");
                String action = sc.next();

                addLog(acc, action);
            }
            else if (choice == 2) {
                System.out.print("Enter action to search: ");
                String action = sc.next();

                searchByAction(action);
            }
            else {
                break;
            }
        }
    }
}
