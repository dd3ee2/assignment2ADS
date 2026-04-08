import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    static Scanner sc = new Scanner(System.in);

    // here we store all created bank accounts
    static LinkedList<BankAccount> accounts = new LinkedList<>();

    // stack is used for transaction history
    static Stack<String> transactionHistory = new Stack<>();

    // queue for bill payments
    static Queue<String> billQueue = new LinkedList<>();

    // queue for account opening requests
    static Queue<BankAccount> accountRequests = new LinkedList<>();

    static int nextAccountNumber = 1001;

    public static void main(String[] args) {
        preloadAccounts();
        showArrayTask();
        mainMenu();
    }

    public static void preloadAccounts() {
        // starting accounts for testing program
        accounts.add(new BankAccount(nextAccountNumber++, "Ali", 150000));
        accounts.add(new BankAccount(nextAccountNumber++, "Sara", 220000));
        accounts.add(new BankAccount(nextAccountNumber++, "Dana", 180000));
    }

    public static void showArrayTask() {
        System.out.println("=== TASK 6. ARRAY OF ACCOUNTS ===");

        // array for physical data structure task
        BankAccount[] arr = new BankAccount[3];
        arr[0] = new BankAccount(9001, "Ali", 150000);
        arr[1] = new BankAccount(9002, "Sara", 220000);
        arr[2] = new BankAccount(9003, "Dana", 180000);

        for (int i = 0; i < arr.length; i++) {
            System.out.println((i + 1) + ". " + arr[i]);
        }

        System.out.println();
    }

    public static void mainMenu() {
        while (true) {
            System.out.println("\n=== BANKING MENU ===");
            System.out.println("1 - Enter Bank");
            System.out.println("2 - Enter ATM");
            System.out.println("3 - Admin Area");
            System.out.println("4 - Exit");
            System.out.print("Choose: ");

            int choice = readInt();

            if (choice == 1) {
                bankMenu();
            } else if (choice == 2) {
                atmMenu();
            } else if (choice == 3) {
                adminMenu();
            } else if (choice == 4) {
                System.out.println("Program finished.");
                break;
            } else {
                System.out.println("Wrong choice.");
            }
        }
    }

    public static void bankMenu() {
        while (true) {
            System.out.println("\n=== BANK MENU ===");
            System.out.println("1 - Add new account");
            System.out.println("2 - Display all accounts");
            System.out.println("3 - Search account by username");
            System.out.println("4 - Deposit money");
            System.out.println("5 - Withdraw money");
            System.out.println("6 - Add bill payment request");
            System.out.println("7 - Display bill queue");
            System.out.println("8 - Submit account opening request");
            System.out.println("9 - Show last transaction");
            System.out.println("10 - Undo last transaction");
            System.out.println("11 - Back");
            System.out.print("Choose: ");

            int choice = readInt();

            if (choice == 1) {
                addNewAccount();
            } else if (choice == 2) {
                displayAllAccounts();
            } else if (choice == 3) {
                searchAccountByUsername();
            } else if (choice == 4) {
                depositMoney();
            } else if (choice == 5) {
                withdrawMoney();
            } else if (choice == 6) {
                addBillPaymentRequest();
            } else if (choice == 7) {
                displayBillQueue();
            } else if (choice == 8) {
                submitAccountOpeningRequest();
            } else if (choice == 9) {
                showLastTransaction();
            } else if (choice == 10) {
                undoLastTransaction();
            } else if (choice == 11) {
                break;
            } else {
                System.out.println("Wrong choice.");
            }
        }
    }

    public static void atmMenu() {
        while (true) {
            System.out.println("\n=== ATM MENU ===");
            System.out.println("1 - Balance enquiry");
            System.out.println("2 - Withdraw");
            System.out.println("3 - Back");
            System.out.print("Choose: ");

            int choice = readInt();

            if (choice == 1) {
                balanceEnquiry();
            } else if (choice == 2) {
                withdrawMoney();
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Wrong choice.");
            }
        }
    }

    public static void adminMenu() {
        while (true) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1 - View pending account requests");
            System.out.println("2 - Process next account request");
            System.out.println("3 - View bill payment queue");
            System.out.println("4 - Process next bill payment");
            System.out.println("5 - Display all accounts");
            System.out.println("6 - Back");
            System.out.print("Choose: ");

            int choice = readInt();

            if (choice == 1) {
                displayPendingRequests();
            } else if (choice == 2) {
                processNextAccountRequest();
            } else if (choice == 3) {
                displayBillQueue();
            } else if (choice == 4) {
                processNextBillPayment();
            } else if (choice == 5) {
                displayAllAccounts();
            } else if (choice == 6) {
                break;
            } else {
                System.out.println("Wrong choice.");
            }
        }
    }

    public static void addNewAccount() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        if (findAccountByUsername(username) != null) {
            System.out.println("This username already exists.");
            return;
        }

        System.out.print("Enter initial balance: ");
        double balance = readDouble();

        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            return;
        }

        BankAccount newAccount = new BankAccount(nextAccountNumber++, username, balance);
        accounts.add(newAccount);

        System.out.println("Account added successfully.");
    }

    public static void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts.");
            return;
        }

        System.out.println("Accounts List:");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.println((i + 1) + ". " + accounts.get(i).getUsername() + " - Balance: " + accounts.get(i).getBalance());
        }
    }

    public static void searchAccountByUsername() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        BankAccount account = findAccountByUsername(username);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Account found:");
            System.out.println(account);
        }
    }

    public static void depositMoney() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        BankAccount account = findAccountByUsername(username);
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Wrong amount.");
            return;
        }

        account.deposit(amount);
        transactionHistory.push("Deposit " + amount + " to " + account.getUsername());

        System.out.println("Deposit successful.");
        System.out.println("New balance: " + account.getBalance());
    }

    public static void withdrawMoney() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        BankAccount account = findAccountByUsername(username);
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter withdraw amount: ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Wrong amount.");
            return;
        }

        if (account.withdraw(amount)) {
            transactionHistory.push("Withdraw " + amount + " from " + account.getUsername());
            System.out.println("Withdraw successful.");
            System.out.println("New balance: " + account.getBalance());
        } else {
            System.out.println("Not enough balance.");
        }
    }

    public static void showLastTransaction() {
        // peek shows the last transaction without deleting it
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions.");
        } else {
            System.out.println("Last transaction: " + transactionHistory.peek());
        }
    }

    public static void undoLastTransaction() {
        // here undo removes only from stack history .
        if (transactionHistory.isEmpty()) {
            System.out.println("No transaction to undo.");
        } else {
            String removed = transactionHistory.pop();
            System.out.println("Undo -> " + removed);
        }
    }

    public static void addBillPaymentRequest() {
        System.out.print("Enter bill name: ");
        String billName = sc.nextLine();

        billQueue.add(billName);
        transactionHistory.push("Bill payment: " + billName);

        System.out.println("Added: " + billName);
    }

    public static void processNextBillPayment() {
        // queue works by FIFO
        if (billQueue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        String bill = billQueue.poll();
        System.out.println("Processing: " + bill);

        if (billQueue.isEmpty()) {
            System.out.println("No bills left.");
        } else {
            System.out.println("Remaining bills:");
            for (String item : billQueue) {
                System.out.println(item);
            }
        }
    }

    public static void displayBillQueue() {
        if (billQueue.isEmpty()) {
            System.out.println("Bill queue is empty.");
            return;
        }

        System.out.println("Bill Queue:");
        for (String bill : billQueue) {
            System.out.println(bill);
        }
    }

    public static void submitAccountOpeningRequest() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        if (findAccountByUsername(username) != null) {
            System.out.println("This username already exists.");
            return;
        }

        if (isUsernameInRequestQueue(username)) {
            System.out.println("This username is already in request queue.");
            return;
        }

        System.out.print("Enter initial balance: ");
        double balance = readDouble();

        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            return;
        }

        BankAccount requestAccount = new BankAccount(nextAccountNumber++, username, balance);
        accountRequests.add(requestAccount);

        System.out.println("Account request added.");
    }

    public static void displayPendingRequests() {
        if (accountRequests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        System.out.println("Pending Requests:");
        for (BankAccount request : accountRequests) {
            System.out.println(request);
        }
    }

    public static void processNextAccountRequest() {
        if (accountRequests.isEmpty()) {
            System.out.println("No requests to process.");
            return;
        }

        BankAccount approved = accountRequests.poll();
        accounts.add(approved);

        System.out.println("Request processed successfully.");
        System.out.println(approved);
    }

    public static void balanceEnquiry() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        BankAccount account = findAccountByUsername(username);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Current balance: " + account.getBalance());
        }
    }

    public static BankAccount findAccountByUsername(String username) {
        // search account in linked list by username
        for (BankAccount account : accounts) {
            if (account.getUsername().equalsIgnoreCase(username)) {
                return account;
            }
        }
        return null;
    }

    public static boolean isUsernameInRequestQueue(String username) {
        for (BankAccount account : accountRequests) {
            if (account.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Enter integer: ");
            }
        }
    }

    public static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Enter number: ");
            }
        }
    }
}