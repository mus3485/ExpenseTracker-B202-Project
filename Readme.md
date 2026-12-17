# Expense Tracker

It's a simple console based java app which keeps track of debit and credit while keeping the balance updated that is saved to file.

## Features

- Adding of Credit (adding money)
- Adding of Debit  (money is deducted or spent)
- Can view all transactions in one list
- Viewing of current balance
- Save all transactions to a file and load them again when the app starts
- Friendly reminder for wrong input for example: letter instead of number, amount being null or in minus, selection of wrong menu option.

## How to Run

1. Open the project folder In IntelliJ IDEA ( java 21 or latest).
2. Open the SRC folder and run the Main.java file by pressing the green button.
3. In the Console choose options from 1 to 5.

### For Command Prompt
Open Command Prompt inside the project folder (the folder that has `src` in it), then run:
```

javac -d out src/*.java
java -cp out Main
```

## Structure of Project

- `Main`: Runs the app, gives the option that can be chosen by user and read what user types.
- `Transaction`: The abstract parent class carrying description,amount and date.
- `Credit` and `Debit`: Child classes of Transaction: Credit is for adding money, Debit deducts money when spent and recorded.
- `Account`: It acts like a wallet. Account hold all the money records and save all in file.
- `AmountException`: Created our own error which pops up when the amount is zero or in minus.


