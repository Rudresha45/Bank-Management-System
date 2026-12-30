
package banking;
import java.util.Scanner;

public class BankService {

    private AccountDAO accountDAO = new AccountDAO();

    public boolean createAccount(Account account,
            String phone, String email, String pinHash) {

        if (account == null) {
            System.out.println("Invalid account!");
            return false;
        }

        if (account.getHolderName() == null ||
                account.getHolderName().trim().isEmpty()) {
            System.out.println("Enter valid customer name!");
            return false;
        }

        if (account.getBalance() < 0) {
            System.out.println("Invalid balance!");
            return false;
        }

        if (pinHash == null || pinHash.isEmpty()) {
            System.out.println("Invalid PIN!");
            return false;
        }

        boolean status = accountDAO.createAccount(
                account, phone, email, pinHash);

        if (status) {
            System.out.println("Account Created Successfully!");
        } else {
            System.out.println("Account Creation Failed!");
        }

        return status;
    }

public void depositMoney(Scanner sc) {

    System.out.print("Enter Account Number: ");
    String accountNumber = sc.nextLine();

    System.out.print("Enter Deposit Amount: ");
    double amount = sc.nextDouble();
    sc.nextLine();

    if (amount <= 0) {
        System.out.println("Invalid Amount!");
        return;
    }

    boolean status = accountDAO.depositMoney(accountNumber, amount);

    if (status) {
        System.out.println("Money Deposited Successfully!");
    } else {
        System.out.println("Deposit Failed! Check Account Number.");
    }
}

public void withdrawMoney(Scanner sc) {

    System.out.print("Enter Account Number: ");
    String accountNumber = sc.nextLine();

    System.out.print("Enter Withdraw Amount: ");
    double amount = sc.nextDouble();
    sc.nextLine();

    if (amount <= 0) {
        System.out.println("Invalid Amount!");
        return;
    }

    boolean status = accountDAO.withdrawMoney(accountNumber, amount);

    if (status) {
        System.out.println("Money Withdrawn Successfully!");
    } else {
        System.out.println("Withdrawal Failed! Check Balance or Account Number.");
    }
}
public void checkBalance(Scanner sc) {

    System.out.print("Enter Account Number: ");
    String accountNumber = sc.nextLine();

    double balance = accountDAO.checkBalance(accountNumber);

    if (balance >= 0) {
        System.out.println("Available Balance: " + balance);
    } else {
        System.out.println("Account Not Found!");
    }
}


public void viewAccount(Scanner sc) {

    System.out.print("Enter Account Number: ");
    String accountNumber = sc.nextLine();

    Account account = accountDAO.viewAccount(accountNumber);

    if (account != null) {
        System.out.println("\n===== ACCOUNT DETAILS =====");
        account.displayAccount();
    } else {
        System.out.println("Account Not Found!");
    }
}

}

