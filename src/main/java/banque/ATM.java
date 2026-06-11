package banque;

public class ATM {

    private int cashReserve;

    public ATM(int cashReserve) {
        this.cashReserve = cashReserve;
    }

    public int getCashReserve() {
        return cashReserve;
    }

    public boolean withdraw(Account account, int amount) {

        if (account.getBalance() < amount) return false;
        if (cashReserve < amount) return false;

        account.debit(amount);
        cashReserve -= amount;

        return true;
    }
}