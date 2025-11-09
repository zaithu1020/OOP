package Encapsulation;

import java.util.Scanner;

public class BankAccess {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount newAccount = new BankAccount("00-02-3536-373", 1000, "Mohammed");
        int choice;
        boolean running = true;

        while (running) {
            System.out.println("----- Welcome To Your Account -----");
            System.out.println();

            System.out.println("1. Deposit Money");
            System.out.println();

            System.out.println("2. Withdraw Money");
            System.out.println();

            System.out.println("3. Check Balance");
            System.out.println();

            System.out.println("4. Exit");
            System.out.println();

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmt = sc.nextDouble();
                    newAccount.deposit(depositAmt);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmt = sc.nextDouble();
                    newAccount.withdraw(withdrawAmt);
                    break;
                case 3:
                    System.out.println("Your current balance is: " + newAccount.getBalance());
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the bank application.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    }


