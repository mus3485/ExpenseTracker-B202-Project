// Money is credit, for example salary or a gift
public class Credit extends Transaction {
    // Hands the three values up to the parent
    public Credit(String description, double amount, String date) {
        super(description, amount, date);
    }
    // Adds the amount to the balance
    @Override
    public double applyTo(double balance) {
        return balance + getAmount();
    }
}
