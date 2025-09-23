package com.mycompany.clase06.controller;

import com.mycompany.clase06.dao.UsuarioDao;
import com.mycompany.clase06.daoImpl.UsuarioDaoImpl;
import com.mycompany.clase06.entity.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Docente
 */
public class UsuarioController extends HttpServlet {

    private UsuarioDao dao = new UsuarioDaoImpl();

    ;
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     * @throws java.sql.SQLException
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
    if (action == null) action = "list";

    switch (action) {
        case "new" -> request.getRequestDispatcher("usuario-form.jsp").forward(request, response);
        case "edit" -> {
            int id = Integer.parseInt(request.getParameter("id"));
            Usuario u = dao.read(id);
            request.setAttribute("usuario", u);
            request.getRequestDispatcher("usuario-form.jsp").forward(request, response);
            }
        case "delete" -> {
            dao.delete(Integer.parseInt(request.getParameter("id")));
            response.sendRedirect("usuario?action=list");
            }
        default -> {
            List<Usuario> lista = dao.readAll();
            request.setAttribute("usuarios", lista);
            request.getRequestDispatcher("usuario.jsp").forward(request, response);
            }
    }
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
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(UsuarioController.class.getName()).log(Level.SEVERE, null, ex);
        }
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
        String id = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");

        if (id == null || id.isEmpty()) {
            try {
                dao.create(new Usuario(0, nombre, email));
            } catch (SQLException ex) {
                Logger.getLogger(UsuarioController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            try {
                dao.update(new Usuario(Integer.parseInt(id), nombre, email));
            } catch (SQLException ex) {
                Logger.getLogger(UsuarioController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        response.sendRedirect("usuario?action=list");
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
