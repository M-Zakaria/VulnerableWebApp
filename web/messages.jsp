<%@ page import="java.sql.*" %>
<html>
<head>
    <title>Messages</title>
</head>
<body>
    
    <% out.print("<h1 style='color: green;'>"+ request.getSession().getAttribute("user")+ " Connecté !</h1>"); %>
    ------------------------------------
    <h2>Fil de messages </h2> 
    
    <!-- Formulaire pour poster un message -->
    <form action="MessageServlet" method="post">
        <textarea name="message" rows="4" cols="50"></textarea><br>
        <input type="submit" value="Envoyer">
    </form>
    
    <hr>
    
    <!-- Affichage des messages - CODE VULNÉRABLE XSS -->
    <%
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "");
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM messages ORDER BY id DESC");
            
            while(rs.next()) {
                String username = rs.getString("username");
                String message = rs.getString("message");
                
                // VULNÉRABILITÉ XSS : Pas d'échappement HTML
                out.println("<div>");
                out.println("<strong>" + username + ":</strong> " + message);
                out.println("</div><br>");
            }
            
            
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    %>
    
    <form method="get" action="MessageServlet">
        <input type="text" name="q" placeholder="Recherche dans les messages">
        <input type="submit" value="Rechercher">
    </form>
    <hr>

</body>
</html>
