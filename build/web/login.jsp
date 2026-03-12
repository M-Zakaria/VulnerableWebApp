<html>
<head>
    <title>Connexion</title>
</head>
<body>
    <h2>Page de connexion</h2>
    
    <% if(request.getParameter("error") != null) { %>
        <p style="color:red;">Identifiants incorrects</p>
    <% } %>
    
    <form action="LoginServlet" method="post">
        Username: <input type="text" name="username"><br><br>
        Password: <input type="password" name="password"><br><br>
        <input type="submit" value="Se connecter">
    </form>
</body>
</html>
