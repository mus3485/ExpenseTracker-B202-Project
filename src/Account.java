import java.util.ArrayList;
import java.io.*;

// The wallet: keeps all transactions, the balance, and saves or loads them from a file
public class Account {
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private double balance = 0;

    // Checks the amount, adds the transaction to the list and updates the balance
    public void addTransaction(Transaction t) throws AmountException {

        if (t.getAmount() <= 0) {
            throw new AmountException("Amount must be more than 0");
        }
        transactions.add(t);
        balance = t.applyTo(balance);
    }

    // Window to read the current balance
    public double getBalance() {
        return balance;
    }

    // Prints every transaction as Type | Description | Amount | Date
    public void showAllTransactions() {
        for (Transaction t : transactions) {
            String type = "Debit";
            if (t instanceof Credit) {
                type = "Credit";
            }
            System.out.println(type + " | " + t.getDescription() + " | " + t.getAmount() + " | " + t.getDate());
        }
    }

    // Writes every transaction as one line in transactions.txt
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

    // Reads transactions.txt when the app starts and puts every transaction back in the wallet
    public void loadFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("transactions.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                double amount = Double.parseDouble(parts[2]);
                if (parts[0].equals("Credit")) {
                    addTransaction(new Credit(parts[1], amount, parts[3]));
                } else {
                    addTransaction(new Debit(parts[1], amount, parts[3]));
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("No saved data yet. Starting fresh.");
        } catch (AmountException e) {
            System.out.println("Wrong input: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Loading problem: " + e.getMessage());
        }
    }
}


