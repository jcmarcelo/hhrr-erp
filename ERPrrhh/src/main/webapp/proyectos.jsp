<%-- 
    Document   : proyectos.jsp
    Created on : 6 jun 2023, 2:03:11
    Author     : juanq
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Proyectos</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Gestión de Proyectos</h1>

        <form action="ProyectosController" method="post">
            <div class="form-group">
                <label for="nombre">Nombre del proyecto:</label>
                <input type="text" id="nombre" name="nombre" required>
            </div>

            <div class="form-group">
                <label for="descripcion">Descripción:</label>
                <textarea id="descripcion" name="descripcion" required></textarea>
            </div>

            <div class="form-group">
                <label for="empresa">Empresa:</label>
                <select id="empresa" name="empresa" required>
                    <%-- Aquí se debe realizar la lógica para mostrar las opciones de empresa --%>
                </select>
            </div>

            <input type="submit" value="Guardar">
        </form>

        <h2>Listado de Proyectos</h2>

        <table>
            <tr>
                <th>Nombre</th>
                <th>Descripción</th>
                <th>Empresa</th>
            </tr>
            <%-- Aquí se debe realizar la lógica para mostrar los proyectos --%>
        </table>
    </div>
</body>
</html>
