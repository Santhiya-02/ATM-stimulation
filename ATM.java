import java.util.Scanner;//package to use scanner class

public class ATM    //class ATM
 {
    private int balance;
    private int pin;
    private String transactionHistory = ""; // Store transaction history as a string

    // Constructor to initialize the ATM with balance and PIN
    public ATM(int balance, int pin) {
        this.balance = balance;
        this.pin = pin;
    }

    // Method to display the menu options
    public void displayMenu() {
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Change PIN");
        System.out.println("5. View Transaction History");
        System.out.println("6. Exit");
    }

    // Method to deposit money into the ATM account and log the transldlaction
    public void deposit(int amount) {
        balance += amount;
        transactionHistory += "Deposited: " + amount + " | New Balance: " + balance + "\n";
        System.out.println("Deposit successful! New balance: " + balance);
    }

    // Method to withdraw money from the ATM account, checking for sufficient funds
    public void withdraw(int amount) {
        if (balance < amount) {
            System.out.println("Insufficient Funds!");
        } else {
            balance -= amount;
            transactionHistory += "Withdrew: " + amount + " | New Balance: " + balance + "\n";
            System.out.println("Withdrawal successful! New balance: " + balance);
        }
    }

    // Method to check the current balance
    public int getBalance() {
        return balance;
    }

    // Method to validate the entered PIN
    public boolean validatePin(int pin) {
        return this.pin == pin;
    }

    // Method to change the PIN
    public void changePin(int newPin) {
        this.pin = newPin;
        transactionHistory += "PIN changed.\n";
        System.out.println("PIN changed successfully!");
    }

    // Method to view transaction history
    public void viewTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:\n" + transactionHistory);
        }
    }

    // Main method to run the ATM simulation
    
     public static void main(String[] args) {
        ATM atm = new ATM(2000, 1234); // Initial balance and PIN of the user
        Scanner scanner= new Scanner(System.in);

        // Ask for the PIN to begin the session
        System.out.print("Enter the PIN: ");
        int enteredPin = scanner.nextInt();

        // Validate the entered PIN
        if (atm.validatePin(enteredPin)) {
            // Run a loop to keep showing the menu until the user chooses to exit
            while (true) {
                atm.displayMenu();
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();

                // Switch case for different actions based on the user's choice
                switch (choice) {
                    case 1: // Check balance of the account
                        System.out.println("Your balance is: " + atm.getBalance());
                        break;

                    case 2: // Deposit the amount
                        System.out.print("Enter amount to deposit: ");
                        int depositAmount = scanner.nextInt();
                        atm.deposit(depositAmount);
                        break;

                    case 3: // Withdraw the amount
                        System.out.print("Enter amount to withdraw: ");
                        int withdrawAmount = scanner.nextInt();
                        atm.withdraw(withdrawAmount);
                        break;

                    case 4: // Change PIN
                        System.out.print("Enter new PIN: ");
                        int newPin = scanner.nextInt();
                        atm.changePin(newPin);
                        break;

                    case 5: // View transaction history
                        atm.viewTransactionHistory();
                        break;

                    case 6: // Exit
                        System.out.println("Thank you for using the ATM! Goodbye.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }
        } else {
            System.out.println("Invalid PIN entered!");
        }
    }
}
