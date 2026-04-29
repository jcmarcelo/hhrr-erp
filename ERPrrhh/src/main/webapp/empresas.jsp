<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Empresas</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Gestión de Empresas</h1>

        <form action="EmpresasController" method="post">
            <div class="form-group">
                <label for="nombre">Nombre de la empresa:</label>
                <input type="text" id="nombre" name="nombre" required>
            </div>

            <div class="form-group">
                <label for="direccion">Dirección:</label>
                <input type="text" id="direccion" name="direccion" required>
            </div>

            <div class="form-group">
                <label for="telefono">Teléfono:</label>
                <input type="text" id="telefono" name="telefono" required>
            </div>

            <input type="submit" value="Guardar">
        </form>

        <h2>Listado de Empresas</h2>

        <table>
            <tr>
                <th>Nombre</th>
                <th>Dirección</th>
                <th>Teléfono</th>
            </tr>
            <%-- Aquí se debe realizar la lógica para mostrar las empresas --%>
        </table>
    </div>
</body>
</html>
