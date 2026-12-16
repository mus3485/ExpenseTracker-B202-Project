// Money debited, for example food or rent
public class Debit extends Transaction{
    // Hands the three values up to the parent
    public Debit(String description, double amount, String date) {
        super(description, amount, date);
    }
    // Deduct the amount from the balance
    @Override
    public double applyTo(double balance) {
        return balance - getAmount();
    }
}
