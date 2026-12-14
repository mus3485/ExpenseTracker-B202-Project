import java.util.ArrayList;

public class Account {
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private double balance = 0;

    public void addTransaction(Transaction t)  throws AmountException {

        if (t.getAmount() <= 0) {
            throw new AmountException("Amount must be more than 0");
        }
        transactions.add(t);
        balance = t.applyTo(balance);
     }
    public double getBalance() {
        return balance;
    }
}

