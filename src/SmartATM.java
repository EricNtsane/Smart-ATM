import java.util.Scanner;
import java.util.HashMap;

public class SmartATM {
    static Scanner scanner = new Scanner(System.in);
    static HashMap<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {
        initializeAccounts();

        System.out.println("Welcome to Bank ATM!");

        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        if (!accounts.containsKey(username)) {
            System.out.println("Account not found. Exiting.");
            return;
        }

        Account currentUser = accounts.get(username);

        if (!verifyPIN(currentUser)) {
            System.out.println("Too many incorrect attempts. Exiting.");
            return;
        }

        int choice;
        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Print Receipt");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // discard invalid input
                System.out.print("Enter your choice: ");
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    currentUser.checkBalance();
                    break;
                case 2:
                    currentUser.deposit();
                    break;
                case 3:
                    currentUser.withdraw();
                    break;
                case 4:
                    currentUser.printReceipt();
                    break;
                case 5:
                    System.out.println("Thank you for using MyATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 5);
    }

    // Verify PIN (3 attempts)
    public static boolean verifyPIN(Account acc) {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter PIN: ");
            String enteredPIN = scanner.nextLine();
            if (enteredPIN.equals(acc.getPIN())) {
                return true;
            } else {
                System.out.println("Incorrect PIN.");
                attempts++;
            }
        }
        return false;
    }

    // Initialize some sample accounts
    public static void initializeAccounts() {
        accounts.put("Thabo", new Account("Thabo", "1234", 1000.0));
        accounts.put("Ntsane", new Account("Ntsane", "5678", 0.0));
        accounts.put("Tlotliso", new Account("Tlotliso", "0000", 5000.0));
    }
}
class Account {
    private final String username;
    private final String pin;
    private double balance;
    private double lastDeposit = 0;
    private double lastWithdrawal = 0;

    Scanner sc = new Scanner(System.in);

    public Account(String username, String pin, double balance) {
        this.username = username;
        this.pin = pin;
        this.balance = balance;
    }

    public String getPIN() {
        return pin;
    }

    public void checkBalance() {
        System.out.println("Your current balance is: M" + balance);
    }

    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Cannot deposit zero or negative amount.");
            return;
        }
        balance += amount;
        lastDeposit = amount;
        System.out.println("Deposited: M" + amount);
    }

    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Cannot withdraw zero or negative amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            lastWithdrawal = amount;
            System.out.println("Withdrawn: M" + amount);
        }
    }

    public void printReceipt() {
        System.out.println("\n--- Transaction Receipt ---");
        System.out.println("User: " + username);
        System.out.println("Last Deposit: M" + lastDeposit);
        System.out.println("Last Withdrawal: M" + lastWithdrawal);
        System.out.println("Current Balance: M" + balance);
        System.out.println("---------------------------");
    }
}
