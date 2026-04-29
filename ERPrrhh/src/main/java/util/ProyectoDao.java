package util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.Proyecto;
import model.User;

public class ProyectoDao {
    // Otros métodos y atributos de la clase
    private Connection connection;
    public ProyectoDao () {
        Log.logdb.info("Vamos a coger conexion en la clase de USERDAO\n");
        connection = DbUtil.getConnection();
        Log.logdb.info("Tenemos la conexion\n");
}
    public void añadirProyecto(Proyecto proyecto) throws SQLException {
        // Lógica para añadir un nuevo proyecto a la base de datos
        
        // Ejemplo de consulta SQL
        String query = "INSERT INTO proyectos (id_proyecto, nombre) VALUES (?, ?)";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, proyecto.getId_proyecto());
            statement.setString(2, proyecto.getNombre());
            statement.executeUpdate();
        }
    }
    
    public void actualizarProyecto(Proyecto proyecto) throws SQLException {
        // Lógica para actualizar los datos de un proyecto en la base de datos
        
        // Ejemplo de consulta SQL
        String query = "UPDATE proyectos SET id_proyecto = ?, nombre = ? WHERE nombre = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, proyecto.getId_proyecto());
            statement.setString(1, proyecto.getNombre());
            statement.executeUpdate();
        }
    }
    public ArrayList<Object> getTrabajadoresProyecto(String nombreProyecto) throws SQLException {
        ArrayList<Object> trabajadores = new ArrayList<>();
        String query = "SELECT * FROM trabajadores WHERE proyecto = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, nombreProyecto);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    // Obtener los datos de cada trabajador y agregarlos a la lista
                    String id_user = resultSet.getString("id_user");
                    String username =resultSet.getString("username");
                    String password =resultSet.getString("password");
                    String dni =resultSet.getString("dni");
                    String nombre =resultSet.getString("nombre");
                    String apellidos =resultSet.getString("apellidos");
                    String fecha_alta =resultSet.getString("fecha_alta");
                    String fecha_baja =resultSet.getString("fecha_baja");
                    String tipo_usuario = resultSet.getString("tipo_usuario");
                    
                    
                    User trabajador = new User(id_user,username,password,dni,nombre,apellidos,fecha_alta,fecha_baja,tipo_usuario);
                    trabajadores.add(trabajador);
                }
            }
        }
        
        return trabajadores;
    }
    public void eliminarProyecto(String nombre) throws SQLException {
        // Lógica para eliminar un proyecto de la base de datos
        
        // Ejemplo de consulta SQL
        String query = "DELETE FROM proyectos WHERE nombre = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, nombre);
            statement.executeUpdate();
        }
    }
}

