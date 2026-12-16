public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Expense Tracker");
        Credit income = new Credit("Part time income", 1350, "2026-10-12");
        System.out.println(income.getDescription());
        System.out.println(income.getAmount());
        System.out.println(income.getDate());
        System.out.println("New Balance: " + income.applyTo(0));

        Debit food = new Debit("Groceries", 50, "2026-12-13");
        System.out.println(food.getDescription());
        System.out.println(food.getAmount());
        System.out.println(food.getDate());
        System.out.println("New Balance: " + food.applyTo(1350));

        Account wallet = new Account();
        wallet.loadFromFile();
        System.out.println("Loaded balance: " + wallet.getBalance());
        wallet.showAllTransactions();
        try {
            wallet.addTransaction(income);
            wallet.addTransaction(food);
            System.out.println("Wallet balance: " + wallet.getBalance());
            wallet.saveToFile();
            wallet.addTransaction(new Debit("Mistake", 0, "2026-12-14"));
        }
        catch (AmountException e) {
            System.out.println(e.getMessage());
        }

    }
}
