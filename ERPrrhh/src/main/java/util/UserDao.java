
package util;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.User;

public class UserDao {

    private Connection connection;

    public UserDao() {
        Log.logdb.info("Vamos a coger conexion en la clase de USERDAO\n");
        connection = DbUtil.getConnection();
        Log.logdb.info("Tenemos la conexion\n");
    }

    public void addUser(User user) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("insert into users(id_user, username, password, dni, nombre, apellidos, fecha_alta, fecha_baja, tipo_usuario) values (?, ?, ?, ?, ?, ?, ?, ?, ? )");
// Parameters start with 1 
            preparedStatement.setString(1, user.getId_user());
            preparedStatement.setString(2, user.getUsername());            
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setString(4, user.getDni());
            preparedStatement.setString(5, user.getNombre());
            preparedStatement.setString(6, user.getApellidos());
            preparedStatement.setString(7, user.getFecha_alta());
            preparedStatement.setString(8, user.getFecha_baja());
            preparedStatement.setString(9, user.getTipo_usuario());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            Log.logdb.error("SQL Exception: " + e);
        }
    }

    public void deleteUser(String userId) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("delete from users where userid=?");
            // Parameters start with 1 
            preparedStatement.setString(1, userId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            Log.logdb.error("SQL Exception: " + e);
        }
    }

    public void updateUser(User user) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("update users set id_user=?, username=?, password=?, dni=?, nombre=?, apellidos=?, fecha_alta=?, fecha_baja=?, tipo_usuario=?" + "where userid=?");
// Parameters start with 1 
            preparedStatement.setString(1, user.getId_user());
            preparedStatement.setString(2, user.getUsername());            
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setString(4, user.getDni());
            preparedStatement.setString(5, user.getNombre());
            preparedStatement.setString(6, user.getApellidos());
            preparedStatement.setString(7, user.getFecha_alta());
            preparedStatement.setString(8, user.getFecha_baja());
            preparedStatement.setString(9, user.getTipo_usuario());
            preparedStatement.setString(10, user.getId_user());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            Log.logdb.error("SQL Exception: " + e + "\n");            
        }
    }

    public List<User> getAllUsers() {
        List<User> userdb = new ArrayList<User>();
        if (connection != null)
        {
            try {
                Statement statement = connection.createStatement();
                ResultSet rs = statement.executeQuery("select * from usuarios");
                while (rs.next()) {
                   
                    String id_user = rs.getString("id_user");
                    String username = rs.getString("username");
                    String password = rs.getString("password");
                    String dni = rs.getString("dni");
                    String nombre = rs.getString("nombre");
                    String apellidos = rs.getString("apellidos");
                    String fecha_alta = rs.getString("fecha_alta");
                    String fecha_baja = rs.getString("fecha_baja");
                    String tipo_usuario = rs.getString("tipo_usuario");
                 
                    
                    User user = new User(id_user,username,password,dni,nombre,apellidos,fecha_alta,fecha_baja,tipo_usuario);
                    userdb.add(user);
                }
            } catch (SQLException e) {
                Log.logdb.error("SQL Exception: " + e + "\n");            
            }
            return userdb;
        }
        else
        {
            Log.logdb.error("No hay conexion con la bbdd\n");
            return null;
        }
       
    }

    public User getUserById(String userId) {
        
        User user = new User(userId);
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where userid=?");
            preparedStatement.setString(1, userId);
            ResultSet rs = preparedStatement.executeQuery();
            
            if (rs.next()) {
                user.setId_user(rs.getString("userid"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setDni(rs.getString("dni"));
                user.setNombre(rs.getString("firstname"));
                user.setApellidos(rs.getString("lastname"));
                user.setFecha_alta(rs.getString("fecha_alta"));
                user.setFecha_baja(rs.getString("fecha_baja")); 
                user.setTipo_usuario(rs.getString("tipo"));
            }
        } catch (SQLException e) {
            Log.logdb.error("SQL Exception: " + e + "\n");
        }
        return user;
    }
}
