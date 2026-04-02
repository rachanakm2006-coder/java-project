import java.util.Scanner;

class ATM {
    private double balance;

    ATM(double initialBalance) {
        balance = initialBalance;
    }

    private void checkBalance() {
        System.out.println("Current Balance: Rs." + balance);
    }

    private void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Rs." + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    private void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else {
            balance -= amount;
            System.out.println("Rs." + amount + " withdrawn successfully.");
        }
    }

    public void startATM() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1: Check Balance 2:Deposit 3:Withdraw 4:Exit" );
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    withdraw(sc.nextDouble());
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Multiple users data
        String[] usernames = {"Anupama", "Nikitha", "Rachana"};
        int[] pins = {7483, 1234, 5678};
        double[] balances = {1000, 2000, 1500};

        System.out.println("Enter Username:");
        String Username = sc.nextLine();

        System.out.println("Enter PIN:");
        int PIN = sc.nextInt();

        int userIndex = -1;

        for (int i = 0; i < usernames.length; i++) {
            if (usernames[i].equals(Username) && pins[i] == PIN) {
                userIndex = i;
                break;
            }
        }

        if (userIndex != -1) {
            System.out.println("Login Successful!");

            ATM userAccount = new ATM(balances[userIndex]);
            userAccount.startATM();

        } else {
            System.out.println("Invalid username and password");
        }

        sc.close();
    }
}