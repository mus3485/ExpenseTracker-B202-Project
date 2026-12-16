// Parent class for every money record: holds the description, amount and date
public abstract class Transaction {
    private String description;
    private double amount;
    private String date;
    // Fills in the three boxes when a new transaction is made
    public Transaction(String description, double amount, String date) {
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    // Windows to read the boxes, because the boxes are private
    public String getDescription() {
        return description;
    }
    public double getAmount() {
        return amount;
    }
    public String getDate() {
        return date;
    }

    // Rule for the children: each one decides how it changes the balance
    public abstract double applyTo(double balance);
}
