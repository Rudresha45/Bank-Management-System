
package banking;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.math.BigDecimal;

public class AccountDAO {

    public boolean createAccount(Account account,
            String phone, String email, String pinHash) {

        String sql = "INSERT INTO accounts "
                + "(account_number, customer_name, phone, "
                + "email, pin_hash, balance) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.setString(2, account.getHolderName());
            ps.setString(3, phone);
            ps.setString(4, email);
            ps.setString(5, pinHash);
            ps.setBigDecimal(6,
                    BigDecimal.valueOf(account.getBalance()));

            int result = ps.executeUpdate();

            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

public boolean depositMoney(String accountNumber, double amount) {

    String sql = "UPDATE accounts SET balance = balance + ? "
               + "WHERE account_number = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setBigDecimal(1, BigDecimal.valueOf(amount));
        ps.setString(2, accountNumber);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean withdrawMoney(String accountNumber, double amount) {

    String sql = "UPDATE accounts SET balance = balance - ? "
               + "WHERE account_number = ? AND balance >= ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setBigDecimal(1, BigDecimal.valueOf(amount));
        ps.setString(2, accountNumber);
        ps.setBigDecimal(3, BigDecimal.valueOf(amount));

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public double checkBalance(String accountNumber) {

    String sql = "SELECT balance FROM accounts "
               + "WHERE account_number = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, accountNumber);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("balance");
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return -1;
}

public Account viewAccount(String accountNumber) {

    String sql = "SELECT * FROM accounts WHERE account_number = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, accountNumber);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                return new Account(
                    rs.getInt("account_id"),
                    rs.getString("account_number"),
                    rs.getString("customer_name"),
                    rs.getDouble("balance")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}


}

