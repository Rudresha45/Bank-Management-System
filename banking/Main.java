
package banking;

import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static BankService bankService = new BankService();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                System.out.print("Enter Account Number: ");
                String accountNumber = sc.nextLine();

                System.out.print("Enter Customer Name: ");
                String holderName = sc.nextLine();

                System.out.print("Enter Initial Balance: ");
                double balance = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Phone Number: ");
                String phone = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter PIN: ");
                String pinHash = sc.nextLine();

                Account account = new Account(0, accountNumber, holderName, balance);

                bankService.createAccount(account, phone, email, pinHash);
                break;

                case 2:
                    bankService.depositMoney(sc);
                    break;

                case 3:
                    bankService.withdrawMoney(sc);
                    break;

                case 4:
                    bankService.checkBalance(sc);
                    break;

                case 5:
                    bankService.viewAccount(sc);
                    break;

                case 6:
                    System.out.println("Thank you for using Bank Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}





