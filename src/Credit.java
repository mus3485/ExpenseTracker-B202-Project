public class Credit {
    private String description;
    private double amount;
    private String date;

    public Credit(String description, double amount, String date) {
        this.description = description;
        this.amount = amount;
        this.date = date;
    }
    public String getDescription() {
        return description;
    }
    public double getAmount() {
        return amount;
    }
    public String getDate() {
        return date;
    }
    public double applyTo(double balance) {
        return balance + amount;
    }
}
