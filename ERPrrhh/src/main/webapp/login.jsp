<%-- 
    Document   : login
    Created on : 6 jun 2023, 2:39:00
    Author     : juanq
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        
        <h1 class="centrado">A continuacion debes loguearte:</h1>
        <br/>   
        <div class="centrado">
            <form method="POST" action="login">
                Usuario: <input type="text" value="admin" name="usuario" id="user" onclick="document.getElementById(" user").value
                = """/><br/><br/>
                Password: <input type="password" value="password" name="password" id="password"/><br/><br/>
                <input type="submit" id="submit" name="submit" value="Entrar!"/>
            </form>
        </div>
    </body>
</html>
