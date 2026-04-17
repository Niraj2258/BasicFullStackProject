import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping",
                "root",
                "niraj@1452"
            );

            PreparedStatement ps = con.prepareStatement(
                "SELECT name, email FROM users WHERE email=?"
            );

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                out.println("<h2>Your Profile</h2>");
                out.println("<p>Name: " + rs.getString("name") + "</p>");
                out.println("<p>Email: " + rs.getString("email") + "</p>");
            } else {
                out.println("User not found");
            }

        } catch(Exception e) {
            out.println(e);
        }
    }
}