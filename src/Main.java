import java.util.Scanner;

// Starts the app, shows the menu and reads what the user types
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Expense Tracker");
        Scanner input = new Scanner(System.in);
        Account wallet = new Account();
        wallet.loadFromFile();
        boolean running = true;

        // Keep showing the menu until the user chooses 5
        while (running) {
            System.out.println("Menu");
            System.out.println("1. Add credit (cash in)");
            System.out.println("2. Add debit (cash out)");
            System.out.println("3. Show all transactions");
            System.out.println("4. Show balance");
            System.out.println("5. Save and exit");
            System.out.print("Choose an option: ");
            String choice = input.nextLine();

            // Options 1 and 2: ask for the details and add a credit or a debit
            if (choice.equals("1") || choice.equals("2")) {
                System.out.print("Enter description: ");
                String description = input.nextLine();
                System.out.print("Enter amount: ");
                String amountText = input.nextLine();
                System.out.print("Enter date (YYYY-MM-DD): ");
                String date = input.nextLine();
                try {
                    double amount = Double.parseDouble(amountText);
                    if (choice.equals("1")) {
                        wallet.addTransaction(new Credit(description, amount, date));
                        System.out.println("Credit added");
                    } else {
                        wallet.addTransaction(new Debit(description, amount, date));
                        System.out.println("Debit added");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                } catch (AmountException e) {
                    System.out.println(e.getMessage());
                }

            } else if (choice.equals("3")) {
                wallet.showAllTransactions();
            } else if (choice.equals("4")) {
                System.out.println("Balance: " + wallet.getBalance());
            } else if (choice.equals("5")) {
                wallet.saveToFile();
                running = false;
                System.out.println("Data saved");
            } else {
                System.out.println("Invalid option. Please choose 1 to 5.");
            }


        }
    }
}
