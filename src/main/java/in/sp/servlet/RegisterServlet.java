package in.sp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;

import in.sp.backend.Accounts;
import in.sp.backend.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String URL = "jdbc:mysql://localhost:3306/banking_system";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "PHW#84#jeor";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        int balance = Integer.parseInt(request.getParameter("balance"));
        String securityPin = request.getParameter("securityPin");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            User user = new User(connection);
            Accounts accounts = new Accounts(connection);

            boolean status = user.register(fullName, email, password);

            if (status) {

                long accountNumber = accounts.open_account(
                        fullName,
                        email,
                        balance,
                        securityPin
                );

                System.out.println("Account Created : " + accountNumber);

                response.sendRedirect("login.jsp");

            } else {

                response.getWriter().println("<h2>Registration Failed!</h2>");

            }

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}