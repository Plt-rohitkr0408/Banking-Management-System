
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankServer server = new BankServer();
        while (true) {
            System.out.println("\n====== Bank Menu ======");
            System.out.println("1. Create account");
            System.out.println("2. Login");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter Account Number :");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Name :");
                    String name = sc.nextLine();
                    System.out.println("Enter Inital Balance :");
                    double amount = sc.nextDouble();
                    System.out.println("Enter 4 digit pin :");
                    int pin = sc.nextInt();
                    server.createUser(name, accNo, amount, pin);
                    break;
                case 2:
                    System.out.println("Enter Account number : ");
                    int AccNo = sc.nextInt();
                    System.out.println("Enter Pin : ");
                    int Pin = sc.nextInt();
                    BankAccount acc = server.login(AccNo, Pin);

                    if (acc != null) {
                        boolean login = true;
                        while (login) {
                            System.out.println("1. Deposite Amount ");
                            System.out.println("2. Withdraw amount ");
                            System.out.println("3. Check balance");
                            System.out.println("4. History ");
                            System.out.println("5. Exit");
                            System.out.println("6. Money Transfers");

                            int opt = sc.nextInt();
                            switch (opt) {
                                case 1:
                                    System.out.println("Enter amount to deposite : ");
                                    double amt = sc.nextDouble();
                                    acc.deposit(amt);
                                    break;
                                case 2:
                                    System.out.println("Withdraw amount :");
                                    double Amt = sc.nextDouble();
                                    acc.withdraw(Amt);
                                    break;
                                case 3:
                                    acc.getbalance();
                                    break;
                                case 4:
                                    acc.showTransection();
                                    break;
                                case 5:
                                    login = false;
                                    break;
                                case 6:
                                    System.out.println("Enter reciever account number : ");
                                    int number = sc.nextInt();
                                    BankAccount reciever = server.checkUser(number);
                                    if (reciever != null) {
                                        System.out.println("Enter Amount : ");
                                        double paise = sc.nextDouble();
                                        server.moneyTransfer(acc, reciever, paise);
                                    } else {
                                        System.out.println("Reciever doestn't Exist");
                                    }

                            }
                        }
                    }
                    break;
                case 3:
                    break;
                case 4:
                    System.exit(0);
                    return;

            }
        }
    }
}

class Transaction {
    String type;
    double amount;
    double balanceAfter;
    LocalDateTime time;

    Transaction(String type, double amount, double balance) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balance;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return time + " " + amount + " is " + type + " balance amount " + balanceAfter;
    }
}

class BankServer {
    private HashMap<Integer, BankAccount> account = new HashMap<>();
    // private int number = 1001;

    public void createUser(String name, int accountNumber, double amount, int pin) {
        if (account.containsKey(accountNumber)) {
            System.out.println("User Already Exist !!");
            return;
        }
        account.put(accountNumber, new BankAccount(name, accountNumber, amount, pin));
        System.out.println("User create Successfully !!");
    }

    public BankAccount login(int AccountNumber, int pin) {
        BankAccount acc = account.get(AccountNumber);
        if (acc.isValidPin(pin)) {
            return acc;
        }
        return null;
    }

    public BankAccount checkUser(int accNo) {
        if (account.containsKey(accNo)) {

            return account.get(accNo);
        }
        return null;
    }

    public void moneyTransfer(BankAccount sender, BankAccount receiver, double amount) {
        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            System.out.println("Money transferred successfully!");
        } else {
            System.out.println("Transfer failed due to insufficient balance!");
        }
    }

}

class BankAccount {
    private String holderName;
    private int accountNumber;
    private double balance;
    private int pin;
    private List<Transaction> trans = new ArrayList<>();

    BankAccount(String name, int acc, double amount, int pin) {
        this.holderName = name;
        this.accountNumber = acc;
        this.balance = amount;
        this.pin = pin;
        trans.add(new Transaction("Account Created", amount, amount));
    }

    public void getAccountNumber() {
        System.out.println("Account Number - " + accountNumber);
    }

    public void getbalance() {
        System.out.println("Balance - " + balance);
        // return balance;
    }

    public void getHolderName() {
        System.out.println("Account holder name -" + holderName);
    }

    public boolean isValidPin(int pin) {
        return this.pin == pin;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount < balance) {
            balance -= amount;
            System.out.println("withdraw successfull");
            trans.add(new Transaction("Withdraw", amount, balance));
            return true;
        }
        
        return false;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Invalid amount");
            return;
        }
        balance += amount;

        System.out.println("Diposite successfull ");
        trans.add(new Transaction("Deposite", amount, balance));
    }

    public void showTransection() {
        for (Transaction t : trans) {
            System.out.println(t);
        }
    }

}
