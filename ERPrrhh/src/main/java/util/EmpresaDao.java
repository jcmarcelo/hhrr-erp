package util;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Empresa;
import model.Proyecto;

public class EmpresaDao {
    
    private Connection connection;
    
    // Constructor que recibe la conexión a la base de datos
    public EmpresaDao() {
        Log.logdb.info("Vamos a coger conexion en la clase de USERDAO\n");
        connection = DbUtil.getConnection();
        Log.logdb.info("Tenemos la conexion\n");
    }
    
    // Método para obtener una lista de todas las empresas en la base de datos
    public List<Empresa> getAllEmpresas() throws SQLException {
        List<Empresa> empresas = new ArrayList<>();
        
        String query = "SELECT * FROM empresas";
        
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                String nombre = resultSet.getString("nombre");
                String direccion = resultSet.getString("direccion");
                String cif = resultSet.getString("cif");
                
                // Obtener los proyectos de la empresa
                List<Proyecto> proyectos = getProyectosByEmpresa(nombre);
                
                // Crear el objeto Empresa y agregarlo a la lista

                Empresa empresa = new Empresa(nombre, direccion, cif, proyectos);
                empresas.add(empresa);
            }
        }
        
        return empresas;
    }
    
    // Método para obtener los proyectos de una empresa en base a su nombre
    private List<Proyecto> getProyectosByEmpresa(String nombreEmpresa) throws SQLException {
    List<Proyecto> proyectos = new ArrayList<>();
    
    String query = "SELECT * FROM proyectos WHERE empresa = ?";
    
    try (PreparedStatement statement = connection.prepareStatement(query)) {
        statement.setString(1, nombreEmpresa);
        
        try (ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String id_proyecto = resultSet.getString("id_proyecto");
                String nombre = resultSet.getString("nombre");
                Proyecto proyecto = new Proyecto(id_proyecto, nombre);
                proyectos.add(proyecto);
            }
        }
    }
        
        return proyectos;
    }
    
    // Método para borrar una empresa por nombre
    public void deleteEmpresa(String nombreEmpresa) throws SQLException {
        String query = "DELETE FROM empresas WHERE nombre = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, nombreEmpresa);
            statement.executeUpdate();
        }
    }
    
    // Método para buscar empresas por nombre
    public List<Empresa> searchEmpresas(String nombre) throws SQLException {
        List<Empresa> empresas = new ArrayList<>();
        
        String query = "SELECT * FROM empresas WHERE nombre LIKE ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, "%" + nombre + "%");
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    String nombreEmpresa = resultSet.getString("nombre");
                    String direccion = resultSet.getString("direccion");
                    String cif = resultSet.getString("cif");
                    
                    // Obtener los proyectos de la empresa
                    List<Proyecto> proyectos = getProyectosByEmpresa(nombreEmpresa);
                    
                    // Crear el objeto Empresa y agregarlo a la lista
                    Empresa empresa = new Empresa(nombreEmpresa, direccion, cif, proyectos);
                    empresas.add(empresa);
                }
            }
        }
        
        return empresas;
    }
    
    // Otros métodos de inserción, actualización, etc. según las necesidades de tu aplicación
    
}
