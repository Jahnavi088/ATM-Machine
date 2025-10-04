import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {
        initializeAccounts();
        runATM();
    }

    private static void initializeAccounts() {
        accounts.add(new Account("Ravi", 1234, 5000));
        accounts.add(new Account("Priya", 2345, 7000));
        accounts.add(new Account("Suresh", 3456, 10000));
        accounts.add(new Account("Anita", 4567, 3000));
        accounts.add(new Account("Kiran", 5678, 8500));
        accounts.add(new Account("Meena", 6789, 12000));
        accounts.add(new Account("Vamsi", 7890, 4500));
        accounts.add(new Account("Rohit", 8901, 6000));
        accounts.add(new Account("Sonia", 9012, 9000));
        accounts.add(new Account("Neha", 1122, 11000));
    }

    private static void runATM() {
        while (true) {
            System.out.println("\n===== ATM Machine =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            System.out.print("Enter your PIN: ");
            int pin = scanner.nextInt();

            Account user = ATMOperations.authenticate(accounts, name, pin);
            if (user == null) {
                System.out.println("Invalid name or PIN.");
                continue;
            }

            switch (choice) {
                case 1 -> ATMOperations.checkBalance(user);
                case 2 -> ATMOperations.deposit(user);
                case 3 -> ATMOperations.withdraw(user);
                case 4 -> ATMOperations.viewTransactions(user);
                case 5 -> {
                    System.out.println("👋 Thank you for using the ATM. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
