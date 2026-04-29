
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


public class UserController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static String INSERT_OR_EDIT = "/user.jsp";
    private static String LIST_USER = "/listUser2.jsp";
    private UserDao dao;
    private Log log;

    public UserController() {
        super();
        dao = new UserDao();
    }
   
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String forward = "";
        Log.log.info("Entramos en el doGet\n");
        String action = request.getParameter("action");
        Log.log.info("Recogemos el parametro action con valor " + action+ "\n");
        if (action.equalsIgnoreCase("delete")) {
            Log.log.info("Parametro valor DELETE");
            String userId =request.getParameter("userId");
            dao.deleteUser(userId);
            forward = LIST_USER;
            request.setAttribute("users", dao.getAllUsers());
        } else if (action.equalsIgnoreCase("edit")) {
            Log.log.info("Parametro valor EDIT");
            forward = INSERT_OR_EDIT;
            String userId = request.getParameter("userId");
            User user = dao.getUserById(userId);
            request.setAttribute("user", user);
        } else if (action.equalsIgnoreCase("listUser")) {
            Log.log.info("Parametro valor LIST\n");
            forward = LIST_USER;
            request.setAttribute("users", dao.getAllUsers());
        } else {
            Log.log.info("Parametro valor vacio vamos a insertar\n");
            forward = INSERT_OR_EDIT;
        }
        RequestDispatcher view = request.getRequestDispatcher(forward);
        view.forward(request, response);
        
        //return;
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Log.log.info("Entramos por el doPost\n");
/*        processRequest(request, response); */
        User user = new User();
        user.setId_user(request.getParameter("userid"));
        String id =request.getParameter("userid");
        user.setDni(request.getParameter("dni"));
        user.setNombre(request.getParameter("firstName"));
        user.setApellidos(request.getParameter("lastName"));                
        user.setPassword(request.getParameter("password"));
        user.setFecha_alta(request.getParameter("fecha_alta"));
        user.setFecha_baja(request.getParameter("fecha_baja"));
        if ( id== null || id.isEmpty()) {
            Log.log.info("Vamos a añadir el usuario\n");
            dao.addUser(user);
        } else {
            user.setId_user((id));
            dao.updateUser(user);
        }
        request.setAttribute("users", dao.getAllUsers());
        RequestDispatcher view = request.getRequestDispatcher(LIST_USER);            
        view.forward(request, response);
        return;
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
