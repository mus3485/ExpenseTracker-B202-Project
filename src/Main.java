public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Expense Tracker");
        Credit income = new Credit("Part time income", 1350, "2026-10-12");
        System.out.println(income.getDescription());
        System.out.println(income.getAmount());
        System.out.println(income.getDate());
        System.out.println("New Balance: " + income.applyTo(0));
    }
}
