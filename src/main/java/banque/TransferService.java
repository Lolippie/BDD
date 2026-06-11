package banque;

public class TransferService {

public boolean transfer(Account sender, Account receiver, int amount, int fee) {

    int total = amount + fee;

    if (sender.getBalance() <= total) {
        return false;
    }

    sender.debit(total);
    receiver.credit(amount);

    return true;
}
}