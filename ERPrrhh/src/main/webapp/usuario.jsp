<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Menú de Trabajador</title>
</head>
<body>
    <h1>Bienvenido, Usuario</h1>
    
    <h2>Datos Personales:</h2>
    <!-- Aquí puedes mostrar los datos personales del usuario -->
    
    <h2>Cliente y Proyecto Actual:</h2>
    <!-- Aquí puedes mostrar el cliente y proyecto en los que está trabajando el usuario -->
    
    <h2>Marcaje Diario:</h2>
    <form method="POST" action="marcar.jsp">
        <input type="submit" value="Marcar Entrada" name="entrada">
        <input type="submit" value="Marcar Salida" name="salida">
    </form>
</body>
</html>
