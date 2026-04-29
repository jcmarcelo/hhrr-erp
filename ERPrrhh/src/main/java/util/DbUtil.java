
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class DbUtil {

    private static Connection connection = null;

    public static Connection getConnection() {
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/rrhh?useTimezone=true&serverTimezone=Europe/Madrid";
        String user = "root";
        String password = "webcs";
        System.out.println("Entramos a conectar con la BBDD");
        if (connection != null) {
            Log.logdb.info("Ya hay una conexion");
            return connection;
        } else {
            try {
                Log.logdb.info("Creamos una nueva conexion");
                Class.forName(driver);
                connection = DriverManager.getConnection(url, user, password);
                Log.logdb.info("Finalizamos config db");
            } catch (ClassNotFoundException e) {
                Log.logdb.error("Error de conexion: " + e);
            } catch (SQLException e) {
                Log.logdb.error("Error de SQL: " + e);
            } catch (Exception e) {
                Log.logdb.error("Error general DB: " + e);
            }

            return connection;
        }
    }
/*
    public static Connection getConnection() throws NullPointerException {
        Log.logdb.debug("Intento de conexion a la base de datos\n");
        try {
            // ES: Obtiene El contexto inicial JNDI naming
            // EN: Get the initial JNDI naming context		
            Context ctx = new InitialContext();
            // ES: Obtiene la factoria de conextiones configurada en Tomcat
            // EN: Get the connection factory configured in Tomcat
            DataSource ds = (DataSource) ctx.lookup("java:/comp/env/jdbc/web2022");
            // ES: Obtiene una conexion
            // EN: Get a connection
            connection = ds.getConnection();
            Log.logdb.debug("Creacion de conexion. Identificador de conexion a bd: " + connection.toString() + " \n");
            connection.setAutoCommit(true);
            Log.logdb.debug("Conexion obtenida!!!!\n");
        } catch (NamingException ex) {
            Log.logdb.error("Error al obtener conexion: " + ex.getExplanation() + "\n");
          
        } catch (SQLException ex) {
            Log.logdb.error("ERROR sql al obtener la conexion " + ex.getSQLState() + " - "
                    + ex.toString()+"\n");
            throw (new NullPointerException("Conexion SQL nula\n"));
        }
        return connection;
    }*/
}
