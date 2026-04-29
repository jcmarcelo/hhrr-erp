package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import model.User;
import util.UserDao;
import util.Log;
import java.util.List;

public class TrabajadorController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UserDao userDao;

    public TrabajadorController() {
        super();
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Obtener el usuario actual (ejemplo)
        String currentUserId = "id";
        User currentUser = userDao.getUserById(currentUserId);

        // Obtener el cliente y proyecto actual (ejemplo)
        String clienteActual = "Cliente ABC";
        String proyectoActual = "Proyecto XYZ";

        // Agregar los datos al request
        request.setAttribute("currentUser", currentUser);
        request.setAttribute("clienteActual", clienteActual);
        request.setAttribute("proyectoActual", proyectoActual);

        // Redirigir al JSP del menú de usuario
        RequestDispatcher view = request.getRequestDispatcher("user_menu.jsp");
        view.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lógica para el marcaje diario (no implementada en este ejemplo)
    }
}