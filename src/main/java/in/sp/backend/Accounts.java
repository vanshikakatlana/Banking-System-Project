package in.sp.backend;
import java.sql.*;
import java.util.Scanner;

public class Accounts {
	private Connection connection;
   
	public Accounts(Connection connection){
	    this.connection = connection;
	}




	public long open_account(String fullName,
            String email,
            int balance,
            String securityPin){
        if(!account_exist(email)) {
            String open_account_query = "INSERT INTO Accounts(account_number, full_name, email, balance, security_pin) VALUES(?, ?, ?, ?, ?)";
            
            try {
                long account_number = generateAccountNumber();
                PreparedStatement preparedStatement = connection.prepareStatement(open_account_query);
                preparedStatement.setLong(1, account_number);
                preparedStatement.setString(2, fullName);
                preparedStatement.setString(3, email);
                preparedStatement.setDouble(4, balance);
                preparedStatement.setString(5, securityPin);
                int rowsAffected = preparedStatement.executeUpdate();
                if (rowsAffected > 0) {
                    return account_number;
                } else {
                    throw new RuntimeException("Account Creation failed!!");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        throw new RuntimeException("Account Already Exist");

    }

    public long getAccount_number(String email) {
 

    	    System.out.println("Email = " + email);

    	    String query = "SELECT account_number FROM Accounts WHERE email = ?";

    	    try {
    	        PreparedStatement preparedStatement = connection.prepareStatement(query);
    	        preparedStatement.setString(1, email);

    	        ResultSet resultSet = preparedStatement.executeQuery();

    	        if(resultSet.next()){
    	            return resultSet.getLong("account_number");
    	        }

    	    } catch (SQLException e){
    	        e.printStackTrace();
    	    }

    	    throw new RuntimeException("Account Number Doesn't Exist!");
    	}



    private long generateAccountNumber() {
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT account_number from Accounts ORDER BY account_number DESC LIMIT 1");
            if (resultSet.next()) {
                long last_account_number = resultSet.getLong("account_number");
                return last_account_number+1;
            } else {
                return 10000100;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return 10000100;
    }

    public boolean account_exist(String email){
        String query = "SELECT account_number from Accounts WHERE email = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, email);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;

    }
    public String getFullName(String email) {

        String query = "SELECT full_name FROM Accounts WHERE email = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("full_name");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "";
    }
    public double getBalance(long accountNumber) {

        String query = "SELECT balance FROM Accounts WHERE account_number = ?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setLong(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

}
