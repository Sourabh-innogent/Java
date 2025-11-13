import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Account> accounts = new ArrayList<>();
    private static LoanService loanService = new LoanService();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = getValidChoice();
            
            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: checkBalance(); break;
                case 5: calculateInterest(); break;
                case 6: applyLoan(); break;
                case 7: System.out.println("Thank you for using our banking system!"); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Banking System ===");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. Calculate Interest (Savings Only)");
        System.out.println("6. Apply for Loan");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getValidChoice() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double getValidAmount() {
        while (true) {
            if (scanner.hasNextDouble()) {
                double amount = scanner.nextDouble();
                if (amount > 0) return amount;
                System.out.print("Amount must be positive! Enter again: ");
            } else {
                System.out.print("Invalid amount! Enter a number: ");
                scanner.next();
            }
        }
    }

    private static void createAccount() {
        scanner.nextLine();
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter initial balance: ");
        double balance = getValidAmount();

        System.out.println("Select account type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice: ");
        
        int type = getValidChoice();
        
        if (type == 1) {
            accounts.add(new SavingAccount(name, balance));
            System.out.println("Savings account created successfully!");
        } else if (type == 2) {
            accounts.add(new CurrentAccount(name, balance));
            System.out.println("Current account created successfully!");
        } else {
            System.out.println("Invalid account type!");
        }
    }

    private static Account selectAccount() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found! Create an account first.");
            return null;
        }

        System.out.println("\nSelect an account:");
        for (int i = 0; i < accounts.size(); i++) {
            Account acc = accounts.get(i);
            String type = acc instanceof SavingAccount ? "Savings" : "Current";
            System.out.println((i + 1) + ". " + acc.name + " (" + type + ")");
        }
        
        System.out.print("Enter account number: ");
        int choice = getValidChoice();
        
        if (choice >= 1 && choice <= accounts.size()) {
            return accounts.get(choice - 1);
        }
        
        System.out.println("Invalid account selection!");
        return null;
    }

    private static void deposit() {
        Account account = selectAccount();
        if (account == null) return;
        
        System.out.print("Enter deposit amount: ");
        double amount = getValidAmount();
        account.deposit(amount);
    }

    private static void withdraw() {
        Account account = selectAccount();
        if (account == null) return;
        
        System.out.print("Enter withdrawal amount: ");
        double amount = getValidAmount();
        account.withdraw(amount);
    }

    private static void checkBalance() {
        Account account = selectAccount();
        if (account == null) return;
        
        account.getBalance();
    }

    private static void calculateInterest() {
        Account account = selectAccount();
        if (account == null) return;
        
        if (!(account instanceof SavingAccount)) {
            System.out.println("Interest calculation is only available for Savings accounts!");
            return;
        }
        
        System.out.print("Enter number of years: ");
        int years = getValidChoice();
        
        if (years <= 0) {
            System.out.println("Years must be positive!");
            return;
        }
        
        ((SavingAccount) account).interestCalculation(years);
    }

    private static void applyLoan() {
        Account account = selectAccount();
        if (account == null) return;
        
        System.out.println("Select loan type:");
        System.out.println("1. Home Loan");
        System.out.println("2. Auto Loan");
        System.out.print("Enter choice: ");
        
        int loanType = getValidChoice();
        
        System.out.print("Enter loan amount: ");
        double amount = getValidAmount();
        
        if (loanType == 1) {
            loanService.applyHomeLoan(account, amount);
        } else if (loanType == 2) {
            loanService.applyAutoLoan(account, amount);
        } else {
            System.out.println("Invalid loan type!");
        }
    }
}