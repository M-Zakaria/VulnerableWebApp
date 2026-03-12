import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "");
            
            // CODE VULNÉRABLE : Concaténation directe sans PreparedStatement
            String query = "SELECT * FROM users WHERE username='" + username + 
                          "' AND password='" + password + "'";
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("user", username);
                response.sendRedirect("messages.jsp");
            } else {
                response.sendRedirect("login.jsp?error=1");
            }
            
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().print(e.getMessage());
        }
    }
}
