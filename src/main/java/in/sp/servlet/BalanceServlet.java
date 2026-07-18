package in.sp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;

import in.sp.backend.AccountManager;
import in.sp.backend.Accounts;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/balance")
public class BalanceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String URL = "jdbc:mysql://localhost:3306/banking_system";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "PHW#84#jeor";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String email = (String) session.getAttribute("email");
        String securityPin = request.getParameter("securityPin");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            Accounts accounts = new Accounts(connection);
            AccountManager accountManager = new AccountManager(connection);

            long accountNumber = accounts.getAccount_number(email);

            float balance = (float) accountManager.check_balance(accountNumber, securityPin);
            if (balance >= 0) {

                request.setAttribute("balance", balance);

                request.getRequestDispatcher("ShowBalance.jsp").forward(request, response);

            } else {

                response.getWriter().println("<h2>Invalid Security PIN!</h2>");

            }

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}