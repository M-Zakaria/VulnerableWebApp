import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class MessageServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String message = request.getParameter("message");
        String username = (String) request.getSession().getAttribute("user");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "");
            
            // Utilisation de PreparedStatement SEULEMENT pour éviter l'erreur SQL
            // mais la vulnérabilité XSS reste dans la JSP
            String query = "INSERT INTO messages (username, message) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            pstmt.setString(2, message);
            pstmt.executeUpdate();
            
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect("messages.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "");
            String q = req.getParameter("q");
            String sql;
            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter out = resp.getWriter();

            if (q == null || q.isEmpty()) {
                sql = "SELECT id, username, message FROM messages ORDER BY id DESC";
            } else {
                // VULNÉRABLE SQLi
                sql = "SELECT id, username, message FROM messages " +
                      "WHERE message LIKE '%" + q + "%' " +
                      "ORDER BY id DESC";
            }

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()) {
                String username = rs.getString("username");
                String message = rs.getString("message");
                out.println("<div>");
                out.println("<strong>" + username + ":</strong> " + message);
                out.println("</div><br>");
            }
            out.println("<hr>");
            out.println("<button onclick=\"history.back()\">Retour</button>");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
}
