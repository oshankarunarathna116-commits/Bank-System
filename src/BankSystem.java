import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {
    private static ArrayList<Account> accounts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        accounts.add(new SavingAccount("SAV-101", "Kasun Perera", 5000.0));
        accounts.add(new CurrentAccount("CUR-202", "Nimal Silva", 2000.0, 5000.0));

        int choice = 0;
        while (choice != 5) {
            System.out.println("\n=== MINI BANKING SYSTEM ===");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> handleDeposit();
                    case 3 -> handleWithdraw();
                    case 4 -> checkBalance();
                    case 5 -> System.out.println("Thank you for using the Banking System!");
                    default -> System.out.println("Invalid choice! Please select 1-5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            }
        }
        scanner.close();
    }

    private static Account findAccount(String accNum) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(accNum)) {
                return acc;
            }
        }
        return null;
    }

    private static void createAccount() {
        System.out.print("Account Type (1 for Savings, 2 for Current): ");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Account Number (e.g., SAV-102): ");
        String accNum = scanner.nextLine();

        if (findAccount(accNum) != null) {
            System.out.println("Account number already exists!");
            return;
        }

        System.out.print("Enter Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Initial Deposit: Rs. ");
        double initialDeposit = Double.parseDouble(scanner.nextLine());

        if (type == 1) {
            if (initialDeposit < 1000) {
                System.out.println("Savings account requires at least Rs. 1000 initial deposit.");
                return;
            }
            accounts.add(new SavingAccount(accNum, name, initialDeposit));
            System.out.println("Savings Account created successfully!");
        } else if (type == 2) {
            System.out.print("Enter Overdraft Limit: Rs. ");
            double limit = Double.parseDouble(scanner.nextLine());
            accounts.add(new CurrentAccount(accNum, name, initialDeposit, limit));
            System.out.println("Current Account created successfully!");
        } else {
            System.out.println("Invalid account type!");
        }
    }

    private static void handleDeposit() {
        System.out.print("Enter Account Number: ");
        Account acc = findAccount(scanner.nextLine());

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Deposit Amount: Rs. ");
        double amount = Double.parseDouble(scanner.nextLine());
        acc.deposit(amount);
    }

    private static void handleWithdraw() {
        System.out.print("Enter Account Number: ");
        Account acc = findAccount(scanner.nextLine());

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Withdrawal Amount: Rs. ");
        double amount = Double.parseDouble(scanner.nextLine());

        
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number (or type 'ALL' to view all): ");
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("ALL")) {
            for (Account acc : accounts) {
                acc.displayInfo();
            }
        } else {
            Account acc = findAccount(input);
            if (acc != null) {
                acc.displayInfo();
            } else {
                System.out.println("Account not found!");
            }
        }
    }
}