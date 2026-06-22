<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.sistema_inventarios.modelo.usuario"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Usuario</title>
    </head>
    <body>
        <h2>Editar Usuario</h2>
        
        <%
            // Cambiado de producto a usuario
            usuario u = (usuario) request.getAttribute("producto");
            if (u != null) {
        %>
        
        <form action="usuarioservlet" method="post">
            <input type="hidden" name="accion" value="actualizar">
            <input type="hidden" name="id" value="<%= u.getIdproducto() %>">
            
            <label>Nombre:</label><br>
            <input type="text" name="nombre" value="<%= u.getNombre() %>" required><br><br>
            
            <label>Clave:</label><br>
            <input type="text" name="clave" value="<%= u.getDescripcion() %>" required><br><br>
            
            <button type="submit">Actualizar</button>
        </form>
        
        <%
            } else {
        %>
            <p>No se encontró el usuario.</p>
        <%
            }
        %>
        
        <br>
        <a href="usuarioservlet?accion=listar">Volver al listado</a>
    </body>
</html>