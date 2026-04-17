import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("Step 1 Servlet Reached");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            out.println("Step 2 : Driver loaded");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping",
                "root",
                "niraj@1452"
            );

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // SUCCESS
                HttpSession session = request.getSession();
                session.setAttribute("email", email);
                response.sendRedirect("home.html");
            } else {
                // FAILURE (THIS YOU MISSED)
                out.println("<h2 style='color:red;'>Invalid Email or Password</h2>");
                out.println("<a href='login.html'>Try Again</a>");
            }

        } catch(Exception e) {
            out.println(e);
        }
    }
}