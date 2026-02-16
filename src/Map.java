class Person {
    private String name;
    private double balance;

    public Person(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void transfer(Person receiver, double amount) {
        this.withdraw(amount);
        receiver.deposit(amount);
        System.out.println(this.name + " transferred " + amount + " to " + receiver.getName());
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }
}
public class Map {
    public static void main(String[] args){

    }
}
