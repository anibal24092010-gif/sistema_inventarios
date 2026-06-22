package com.mycompany.sistema_inventarios.servlet;

import com.mycompany.sistema_inventarios.dao.usuarioDAO;
import com.mycompany.sistema_inventarios.modelo.usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "usuarioservlet", urlPatterns = {"/usuarioservlet"})
public class usuarioservlet extends HttpServlet {

    private final usuarioDAO dao = new usuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
                List<usuario> lista = dao.listar();
                request.setAttribute("listaProductos", lista);
                request.getRequestDispatcher("listar.jsp").forward(request, response);
                break;

            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                usuario uEditar = dao.buscarPorId(idEditar);
                request.setAttribute("producto", uEditar);
                request.getRequestDispatcher("editar.jsp").forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
                response.sendRedirect("usuarioservlet?accion=listar");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");

        if ("guardar".equals(accion)) {
            String nombre = request.getParameter("nombre");
            String clave = request.getParameter("clave");

            usuario nuevo = new usuario();
            nuevo.setNombre(nombre);
            nuevo.setDescripcion(clave); 
            nuevo.setCantidad(0);
            nuevo.setPrecio(0.0);

            dao.insertar(nuevo);
            response.sendRedirect("usuarioservlet?accion=listar");

        } else if ("actualizar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            String nombre = request.getParameter("nombre");
            String clave = request.getParameter("clave");

            usuario actualizado = new usuario();
            actualizado.setIdproducto(id);
            actualizado.setNombre(nombre);
            actualizado.setDescripcion(clave);
            actualizado.setCantidad(0);
            actualizado.setPrecio(0.0);

            dao.actualizar(actualizado);
            response.sendRedirect("usuarioservlet?accion=listar");
        }
    }
}