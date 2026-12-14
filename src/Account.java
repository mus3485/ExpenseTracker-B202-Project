import java.util.ArrayList;
import java.io.*;

public class Account {
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private double balance = 0;

    public void addTransaction(Transaction t) throws AmountException {

        if (t.getAmount() <= 0) {
            throw new AmountException("Amount must be more than 0");
        }
        transactions.add(t);
        balance = t.applyTo(balance);
    }

    public double getBalance() {
        return balance;
    }

    public void saveToFile() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("transactions.txt"));
            for (Transaction t : transactions) {
                String type = "Debit";
                if (t instanceof Credit) {
                    type = "Credit";
                }
                writer.write(type + "," + t.getDescription() + "," + t.getAmount() + "," + t.getDate());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }


    }
}

