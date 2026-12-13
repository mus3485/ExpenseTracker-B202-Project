public class Credit extends Transaction {

    public Credit(String description, double amount, String date) {
        super(description, amount, date);
    }
    @Override
    public double applyTo(double balance) {
        return balance + getAmount();
    }
}
