package util;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Marcaje;
import util.DbUtil;
import util.Log;

public class MarcajeDao {
    private Connection connection;

    public MarcajeDao() {
        Log.logdb.info("Vamos a coger conexion en la clase de USERDAO\n");
        connection = DbUtil.getConnection();
        Log.logdb.info("Tenemos la conexion\n");
    }

    public List<Marcaje> getMarcajesByUsuario(String idUsuario) throws SQLException {
        List<Marcaje> marcajes = new ArrayList<>();
        
        String query = "SELECT * FROM marcajes WHERE id_usuario = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, idUsuario);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    String id = resultSet.getString("id");
                    String fecha = resultSet.getString("fecha");
                    String tipoMarcaje = resultSet.getString("tipo_marcaje");
                    String idUsuarioMarcaje = resultSet.getString("id_usuario");
                    
                    Marcaje marcaje = new Marcaje(id, fecha, tipoMarcaje, idUsuarioMarcaje);
                    marcajes.add(marcaje);
                }
            }
        }
        
        return marcajes;
    }
    
    public void añadirMarcaje(Marcaje marcaje) throws SQLException {
        String query = "INSERT INTO marcajes (id, fecha, tipo_marcaje, id_usuario) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, marcaje.getId());
            statement.setString(2, marcaje.getFecha());
            statement.setString(3, marcaje.getTipo_marcaje());
            statement.setString(4, marcaje.getId_usuario());
            statement.executeUpdate();
        }
    }
    
    public void eliminarMarcaje(String id) throws SQLException {
        String query = "DELETE FROM marcajes WHERE id = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }
}
