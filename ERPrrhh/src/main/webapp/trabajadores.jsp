<%-- 
    Document   : trabajadores.jsp
    Created on : 6 jun 2023, 2:05:42
    Author     : juanq
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Trabajadores</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Gestión de Trabajadores</h1>

        <form action="TrabajadoresController" method="post">
            <div class="form-group">
                <label for="nombre">Nombre:</label>
                <input type="text" id="nombre" name="nombre" required>
            </div>

            <div class="form-group">
                <label for="empresa">Empresa:</label>
                <select id="empresa" name="empresa" required>
                    <%-- Aquí se debe realizar la lógica para mostrar las opciones de empresa --%>
                </select>
            </div>

            <div class="form-group">
                <label for="proyecto">Proyecto:</label>
                <select id="proyecto" name="proyecto" required>
                    <%-- Aquí se debe realizar la lógica para mostrar las opciones de proyecto --%>
                </select>
            </div>

            <input type="submit" value="Guardar">
        </form>

        <h2>Listado de Trabajadores</h2>

        <table>
            <tr>
                <th>Nombre</th>
                <th>Empresa</th>
                <th>Proyecto</th>
            </tr>
            <%-- Aquí se debe realizar la lógica para mostrar los trabajadores --%>
        </table>
    </div>
</body>
</html>
