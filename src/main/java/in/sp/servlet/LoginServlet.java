package in.sp.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;

import in.sp.backend.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String URL = "jdbc:mysql://localhost:3306/banking_system";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "PHW#84#jeor";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            User user = new User(connection);

            String result = user.login(email, password);

            if (result != null) {

                HttpSession session = request.getSession();

                session.setAttribute("email", email);

                response.sendRedirect("dashboard.jsp");

            } else {

                response.getWriter().println("<h2>Invalid Email or Password</h2>");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}