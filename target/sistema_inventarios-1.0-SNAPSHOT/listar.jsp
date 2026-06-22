<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.mycompany.sistema_inventarios.modelo.usuario"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Lista de Usuarios</title>
    </head>
    <body>
        <h2>Usuarios Registrados</h2>
        
        <a href="index.jsp">Nuevo usuario</a>
        <br><br>

        <%
            List<usuario> lista = (List<usuario>) request.getAttribute("listaProductos");
            if (lista != null && !lista.isEmpty()) {
        %>
        
        <table border="1" cellpadding="8">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Clave</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (usuario u : lista) {
                %>
                <tr>
                    <td><%= u.getIdproducto() %></td>
                    <td><%= u.getNombre() %></td>
                    <td><%= u.getDescripcion() %></td>
                    <td>
                        <a href="usuarioservlet?accion=editar&id=<%= u.getIdproducto() %>">Editar</a> 
                        | 
                        <a href="usuarioservlet?accion=eliminar&id=<%= u.getIdproducto() %>" 
                           onclick="return confirm('¿Desea eliminar este usuario?');">
                           Eliminar
                        </a>
                    </td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
        
        <%
            } else {
        %>
            <p>No hay usuarios registrados.</p>
        <%
            }
        %>
    </body>
</html>