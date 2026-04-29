<%-- 
    Document   : marcajes.jsp
    Created on : 6 jun 2023, 2:06:00
    Author     : juanq
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Marcajes</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Gestión de Marcajes</h1>

        <form action="MarcajesController" method="post">
            <div class="form-group">
                <label for="trabajador">Trabajador:</label>
                <select id="trabajador" name="trabajador" required>
                    <%-- Aquí se debe realizar la lógica para mostrar las opciones de trabajador --%>
                </select>
            </div>

            <div class="form-group">
                <label for="fecha">Fecha:</label>
                <input type="date" id="fecha" name="fecha" required>
            </div>

            <div class="form-group">
                <label for="entrada">Hora de entrada:</label>
                <input type="time" id="entrada" name="entrada" required>
            </div>

            <div class="form-group">
                <label for="salida">Hora de salida:</label>
                <input type="time" id="salida" name="salida" required>
            </div>

            <input type="submit" value="Guardar">
        </form>

        <h2>Listado de Marcajes</h2>

        <table>
            <tr>
                <th>Trabajador</th>
                <th>Fecha</th>
                <th>Hora de entrada</th>
                <th>Hora de salida</th>
            </tr>
            <%-- Aquí se debe realizar la lógica para mostrar los marcajes --%>
        </table>
    </div>
</body>
</html>
