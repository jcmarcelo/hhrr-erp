
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link type="text/css" href="https://code.jquery.com/ui/1.12.1/themes/ui-lightness/jquery-ui.css" rel="stylesheet" /> 
        <script type="text/javascript" src="https://code.jquery.com/jquery-1.12.4.min.js"></script>
        <link href='https://fonts.googleapis.com/css?family=Roboto' rel='stylesheet' type='text/css'>
        <link href="css/estilo.css" rel="stylesheet" type="text/css">
        <title>Add new user</title> 
    </head> 
    <body> 
        <script> $(function() { $('input[name=dob]').datepicker(); }); </script>
        <form method="POST" action='UserController' name="frmAddUser" class="formulario"> 
            User ID : <input class="input-group" type="text" readonly="readonly" name="userid" value="<c:out value="${user.userid}" />" /> <br /> 
            Nombre : <input class="input-group" type="text" name="firstName" value="<c:out value="${user.firstName}" />" /> <br /> 
            Apellido : <input class="input-group" type="text" name="lastName" value="<c:out value="${user.lastName}" />" /> <br />             
            Email : <input class="input-group" type="text" name="email" value="<c:out value="${user.email}" />" /> <br /> 
            <input type="submit" value="Submit" /> 
        </form> 
    </body> 
</html>