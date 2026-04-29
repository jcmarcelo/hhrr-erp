<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Página de inicio</title>
</head>
<body>
    <h1>Bienvenido a la aplicación</h1>
    <br/>
    <h3>Iniciar sesión</h3>
    <form method="POST" action="login">
        Usuario: <input type="text" name="usuario"><br/><br/>
        Contraseña: <input type="password" name="contrasena"><br/><br/>
        <input type="submit" value="Iniciar sesión">
    </form>
</body>
</html>
<%-- 
    Document   : index
    Created on : Dec 6, 2020, 7:49:19 AM
    Author     : Javi
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Pagina de entrada a la app</title>
        <link type="text/css" href="https://code.jquery.com/ui/1.12.1/themes/ui-lightness/jquery-ui.css" rel="stylesheet" /> 
        <script type="text/javascript" src="https://code.jquery.com/jquery-1.12.4.min.js"></script>
        <link href='https://fonts.googleapis.com/css?family=Roboto' rel='stylesheet' type='text/css'>
        <link href="css/estilo.css" rel="stylesheet" type="text/css">
    </head>
    <body>
        <h2>Bienvenido a la demomvc</h2>
        <a href="UserController?action=listUser">Lista usuarios</a>
        
        <form action="UserController">
            <input type="submit" value="Enviar">
            
        </form>
    </body>
</html>


<h3>Panel de RRHH</h3>
    <c:if test="${usuario == 'RRHH'}">
        <p>Gestiona la información de las empresas, proyectos, trabajadores y marcajes:</p>
        <ul>
            <li><a href="empresas.jsp">Empresas</a></li>
            <li><a href="proyectos.jsp">Proyectos</a></li>
            <li><a href="trabajadores.jsp">Trabajadores</a></li>
            <li><a href="marcajes.jsp">Marcajes</a></li>
        </ul>
        <p>Solicita un informe:</p>
        <ul>
            <li><a href="informe.jsp?tipo=semanal">Informe semanal</a></li>
            <li><a href=
                   "informe.jsp?tipo=mensual">Informe mensual</a></li>
            <li><a href="informe.jsp?tipo=anual">Informe anual</a></li>
            <li><a href="informe.jsp?tipo=periodo">Informe por periodo</a></li>
        </ul>
    </c:if>
    
    <h3>Panel de Empleados</h3>
    <c:if test="${usuario == 'Empleado'}">
        <p>Realiza el marcaje diario:</p>
        <form action="marcaje.jsp" method="post">
            <input type="submit" value="Marcaje de entrada">
            <input type="submit" value="Marcaje de salida">
        </form>
        <p>Datos personales:</p>
        <ul>
            <li>Nombre: ${nombre}</li>
            <li>Cliente: ${cliente}</li>
            <li>Proyecto: ${proyecto}</li>
        </ul>
    </c:if>



<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Página de inicio</title>
    <link href="css/estilo.css" rel="stylesheet" type="text/css">
</head>
<body>
    <h1>Bienvenido a Ingenieros al Peso S.A.</h1>
    <br/>
    <h3>Panel de RRHH</h3>
    <c:if test="${usuario == 'A'}">
        <p>Gestiona la información de las empresas, proyectos, trabajadores y marcajes:</p>
        <ul>
            <li><a href="empresas.jsp">Empresas</a></li>
            <li><a href="proyectos.jsp">Proyectos</a></li>
            <li><a href="trabajadores.jsp">Trabajadores</a></li>
            <li><a href="marcajes.jsp">Marcajes</a></li>
        </ul>
        <p>Solicita un informe:</p>
        <ul>
            <li><a href="informe.jsp?tipo=semanal">Informe semanal</a></li>
            <li><a href="informe.jsp?tipo=mensual">Informe mensual</a></li>
            <li><a href="informe.jsp?tipo=anual">Informe anual</a></li>
            <li><a href="informe.jsp?tipo=periodo">Informe por periodo</a></li>
        </ul>
    </c:if>
    
    <h3>Panel de Empleados</h3>
    <c:if test="${usuario == 'U'}">
        <p>Realiza el marcaje diario:</p>
        <form action="marcaje.jsp" method="post">
            <input type="submit" value="Marcaje de entrada">
            <input type="submit" value="Marcaje de salida">
        </form>
        <p>Datos personales:</p>
        <ul>
            <li>Nombre: ${nombre}</li>
            <li>Cliente: ${cliente}</li>
            <li>Proyecto: ${proyecto}</li>
        </ul>
    </c:if>
</body>
</html>
--%>