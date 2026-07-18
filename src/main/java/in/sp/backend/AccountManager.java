package in.sp.backend;
import java.sql.*;



public class AccountManager {
	private Connection connection;
  
	public AccountManager(Connection connection){
	    this.connection = connection;
	}


	public boolean credit_money(long accountNumber,
            double amount,
            String securityPin) throws SQLException {
        

        try {
            connection.setAutoCommit(false);
            if(accountNumber != 0) {
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Accounts WHERE account_number = ? and security_pin = ? ");
                preparedStatement.setLong(1, accountNumber);
                preparedStatement.setString(2, securityPin);
                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) { 
                    String credit_query = "UPDATE Accounts SET balance = balance + ? WHERE account_number = ?";
                    PreparedStatement preparedStatement1 = connection.prepareStatement(credit_query);
                    preparedStatement1.setDouble(1, amount);
                    preparedStatement1.setLong(2, accountNumber);
                    int rowsAffected = preparedStatement1.executeUpdate();
                    if (rowsAffected > 0) {
                        System.out.println("Rs."+amount+" credited Successfully");
                        String transactionQuery = "INSERT INTO Transactions(sender_account, receiver_account, transaction_type, amount, status) VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps = connection.prepareStatement(transactionQuery);
                        ps.setNull(1, java.sql.Types.BIGINT);
                        ps.setLong(2, accountNumber);
                        ps.setString(3, "CREDIT");
                        ps.setDouble(4, amount);
                        ps.setString(5, "SUCCESS");

                        ps.executeUpdate();
                        connection.commit();
                        connection.setAutoCommit(true);
                        return true;
                        
                    } else {
                        System.out.println("Transaction Failed!");
                        connection.rollback();
                        connection.setAutoCommit(true);
                        return false;
                    }
                }else{
                    System.out.println("Invalid Security Pin!");
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return false;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        connection.setAutoCommit(true);
        return false;
    }

	public boolean debit_money(long accountNumber, double amount, String securityPin) {

	    try {

	        connection.setAutoCommit(false);

	        String query = "SELECT * FROM Accounts WHERE account_number=? AND security_pin=?";

	        PreparedStatement ps = connection.prepareStatement(query);
	        ps.setLong(1, accountNumber);
	        ps.setString(2, securityPin);

	        ResultSet rs = ps.executeQuery();

	        if (!rs.next()) {
	            connection.rollback();
	            connection.setAutoCommit(true);
	            return false;
	        }

	        double currentBalance = rs.getDouble("balance");

	        if (amount > currentBalance) {
	            connection.rollback();
	            connection.setAutoCommit(true);
	            return false;
	        }

	        String debitQuery = "UPDATE Accounts SET balance = balance - ? WHERE account_number=?";

	        PreparedStatement ps2 = connection.prepareStatement(debitQuery);
	        ps2.setDouble(1, amount);
	        ps2.setLong(2, accountNumber);

	        int rows = ps2.executeUpdate();

	        if (rows > 0) {

	            String transactionQuery =
	                    "INSERT INTO Transactions(sender_account,receiver_account,transaction_type,amount,status) VALUES(?,?,?,?,?)";

	            PreparedStatement ps3 = connection.prepareStatement(transactionQuery);

	            ps3.setLong(1, accountNumber);
	            ps3.setNull(2, java.sql.Types.BIGINT);
	            ps3.setString(3, "DEBIT");
	            ps3.setDouble(4, amount);
	            ps3.setString(5, "SUCCESS");

	            ps3.executeUpdate();

	            connection.commit();
	            connection.setAutoCommit(true);

	            return true;
	        }

	        connection.rollback();
	        connection.setAutoCommit(true);

	    } catch (Exception e) {
	        e.printStackTrace();

	        try {
	            connection.rollback();
	            connection.setAutoCommit(true);
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }

	    return false;
	}

	public boolean transfer_money(long senderAccountNumber,
            long receiverAccountNumber,
            double amount,
            String securityPin) {

try {

connection.setAutoCommit(false);

String query = "SELECT * FROM Accounts WHERE account_number=? AND security_pin=?";

PreparedStatement ps = connection.prepareStatement(query);
ps.setLong(1, senderAccountNumber);
ps.setString(2, securityPin);

ResultSet rs = ps.executeQuery();

if (!rs.next()) {
connection.rollback();
connection.setAutoCommit(true);
return false;
}

double currentBalance = rs.getDouble("balance");

if (amount > currentBalance) {
connection.rollback();
connection.setAutoCommit(true);
return false;
}

String debitQuery = "UPDATE Accounts SET balance = balance - ? WHERE account_number=?";
String creditQuery = "UPDATE Accounts SET balance = balance + ? WHERE account_number=?";

PreparedStatement debitPs = connection.prepareStatement(debitQuery);
PreparedStatement creditPs = connection.prepareStatement(creditQuery);

debitPs.setDouble(1, amount);
debitPs.setLong(2, senderAccountNumber);

creditPs.setDouble(1, amount);
creditPs.setLong(2, receiverAccountNumber);

int debitRows = debitPs.executeUpdate();
int creditRows = creditPs.executeUpdate();

if (debitRows > 0 && creditRows > 0) {

String transactionQuery =
  "INSERT INTO Transactions(sender_account, receiver_account, transaction_type, amount, status) VALUES(?,?,?,?,?)";

PreparedStatement tps = connection.prepareStatement(transactionQuery);

tps.setLong(1, senderAccountNumber);
tps.setLong(2, receiverAccountNumber);
tps.setString(3, "TRANSFER");
tps.setDouble(4, amount);
tps.setString(5, "SUCCESS");

tps.executeUpdate();

connection.commit();
connection.setAutoCommit(true);

return true;
}

connection.rollback();
connection.setAutoCommit(true);

} catch (Exception e) {

e.printStackTrace();

try {
connection.rollback();
connection.setAutoCommit(true);
} catch (Exception ex) {
ex.printStackTrace();
}
}

return false;
}

	public double check_balance(long accountNumber, String securityPin) {

	    try {

	        String query = "SELECT balance FROM Accounts WHERE account_number=? AND security_pin=?";

	        PreparedStatement ps = connection.prepareStatement(query);

	        ps.setLong(1, accountNumber);
	        ps.setString(2, securityPin);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getDouble("balance");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return -1;
	}
	public ResultSet transactionHistory(long accountNumber) {

	    try {

	        String query = "SELECT * FROM Transactions WHERE sender_account=? OR receiver_account=? ORDER BY transaction_date DESC";

	        PreparedStatement ps = connection.prepareStatement(query);

	        ps.setLong(1, accountNumber);
	        ps.setLong(2, accountNumber);

	        return ps.executeQuery();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return null;
	}


}
