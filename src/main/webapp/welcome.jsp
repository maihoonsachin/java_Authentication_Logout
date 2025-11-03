<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("index.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>
</head>
<body>
    <h2>Welcome, <%= session.getAttribute("user") %>!</h2>
    <form action="logout" method="post">
        <input type="submit" value="Logout">
    </form>
</body>
</html>
