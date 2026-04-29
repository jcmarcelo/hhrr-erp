package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import util.*;
import controller.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import model.User;

@WebServlet(name = "login", value = "/login")
public class LoginController extends HttpServlet {
    private Log log;
    String forward;
    private final String userID = "admin";
    private final String password = "password";
    public LoginController (){
        super();
        UserDao dao = new UserDao();
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Log.log.info("Entramos por el doGet");
        forward="index.jsp";
        RequestDispatcher view = request.getRequestDispatcher(forward);
        view.forward(request, response);

    }

    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String usuario = request.getParameter("usuario");
    String contrasena = request.getParameter("contrasena");

    // Realizar la validación de inicio de sesión en la base de datos
    String tipoUsuario = validarInicioSesion(usuario, contrasena);

    if (tipoUsuario != null) {
        // Establecer información en la sesión
        HttpSession session = request.getSession();
        session.setAttribute("usuario", usuario);
        session.setAttribute("tipoUsuario", tipoUsuario);

        // Redirigir al usuario a la página correspondiente
        if (tipoUsuario.equals("A")) {
            response.sendRedirect("rrhh.jsp");
        } else {
            response.sendRedirect("usuario.jsp");
        }
    } else {
        // Redirigir al usuario de vuelta a la página de inicio de sesión con un mensaje de error
        response.sendRedirect("index.jsp?error=1");
    }
}

private String validarInicioSesion(String usuario, String contrasena) {
    UserDao userDao = new UserDao(); // Crea una instancia de UserDao
    
    List<User> usuarios = userDao.getAllUsers(); // Obtiene la lista de usuarios
    
    for (User user : usuarios) {
        if (user.getId_user().equals(usuario) && user.getPassword().equals(contrasena)) {
            return user.getTipo_usuario(); // Retorna el tipo de usuario si encuentra una coincidencia
        }
    }
    
    return null; // Retorna null si no encuentra una coincidencia
}

}
