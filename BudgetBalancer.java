
import java.util.Scanner;

public class BudgetBalancer {

    private static final BankAccount[] accounts = new BankAccount[100];
    private static int accountCount = 0;

    public static void main(String[] args) {

        // Load accounts from file
        try (Scanner scanner = new Scanner(System.in)) {
            // Load accounts from file
            FileHandler.loadAccounts(accounts, new int[]{accountCount});

            int choice = 0;

            System.out.println("Welcome to Budget Balancer!");
            System.out.println("Hi! I'm your friendly budget buddy.");
            System.out.println("Let's get started!");

            while (choice != 9) {
                MainMenu.showMenu();

                try {
                    System.out.print("Choose: ");
                    choice = Integer.parseInt(scanner.nextLine());

                    switch (choice) {
                        case 1 ->
                            createChecking(scanner);
                        case 2 ->
                            createSavings(scanner);
                        case 3 ->
                            createStudent(scanner);
                        case 4 ->
                            deposit(scanner);
                        case 5 ->
                            withdraw(scanner);
                        case 6 ->
                            checkBalance(scanner);
                        case 7 ->
                            listAccounts();
                        case 8 ->
                            FileHandler.saveAccounts(accounts, accountCount);
                        case 9 ->
                            System.out.println("Thank you for visiting Budget Balancer! Good bye!");

                        default ->
                            System.out.println("Invalid input. Please try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please try again.");
                }
            }
        }
    }

    // -------------------------------------------
    // ACCOUNT METHODS
    // -------------------------------------------
    private static void addAccount(BankAccount acc) {
        accounts[accountCount++] = acc;
        System.out.println("Account successfully created!");
        System.out.println(acc.details());
    }

    private static BankAccount findAccount(String accountNumber) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }
        return null;
    }

    private static void createChecking(Scanner sc) {
        try {
            System.out.print("Account number: ");
            String num = sc.nextLine();
            System.out.print("Holder name: ");
            String name = sc.nextLine();
            System.out.print("Initial balance: ");
            double balance = Double.parseDouble(sc.nextLine());
            System.out.print("Overdraft limit: ");
            double overdraft = Double.parseDouble(sc.nextLine());

            addAccount(new CheckingAccount(num, name, balance, overdraft));
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static void createSavings(Scanner sc) {
        try {
            System.out.print("Account number: ");
            String num = sc.nextLine();
            System.out.print("Holder name: ");
            String name = sc.nextLine();
            System.out.print("Initial balance: ");
            double balance = Double.parseDouble(sc.nextLine());
            System.out.print("Interest rate: ");
            double rate = Double.parseDouble(sc.nextLine());

            addAccount(new SavingsAccount(num, name, balance, rate));
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static void createStudent(Scanner sc) {
        try {
            System.out.print("Account number: ");
            String num = sc.nextLine();
            System.out.print("Holder name: ");
            String name = sc.nextLine();
            System.out.print("Initial balance: ");
            double balance = Double.parseDouble(sc.nextLine());
            System.out.print("Has scholarship (true/false): ");
            boolean scholar = Boolean.parseBoolean(sc.nextLine());

            addAccount(new StudentAccount(num, name, balance, scholar));
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static void deposit(Scanner sc) {
        System.out.print("Account number: ");
        String num = sc.nextLine();
        BankAccount acc = findAccount(num);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        try {
            System.out.print("Amount: ");
            double amount = Double.parseDouble(sc.nextLine());
            acc.deposit(amount);
            System.out.println("Deposit successful.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    private static void withdraw(Scanner sc) {
        System.out.print("Account number: ");
        String num = sc.nextLine();
        BankAccount acc = findAccount(num);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        try {
            System.out.print("Amount: ");
            double amount = Double.parseDouble(sc.nextLine());
            if (acc.withdraw(amount)) {
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Insufficient funds.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    private static void checkBalance(Scanner sc) {
        System.out.print("Account number: ");
        BankAccount acc = findAccount(sc.nextLine());
        if (acc == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Balance: ₱" + acc.getBalance());
        }
    }

    private static void listAccounts() {
        if (accountCount == 0) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("\n--- Accounts ---");
        for (int i = 0; i < accountCount; i++) {
            System.out.println(accounts[i].details());
        }
    }
}
