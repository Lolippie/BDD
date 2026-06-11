package banque;

public class Account {

    private final int id;
    private final String type;
    private int balance;

    public Account(int id, String type, int balance) {
        this.id = id;
        this.type = type;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public int getBalance() {
        return balance;
    }

    public void debit(int amount) {
        this.balance -= amount;
    }

    public void credit(int amount) {
        this.balance += amount;
    }
}