<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Registro de Usuarios</title>
    </head>
    <body>
        <h2>Formulario de Registro</h2>
        
        <form action="usuarioservlet" method="post">
            <input type="hidden" name="accion" value="guardar">
            
            <label>Nombre:</label><br>
            <input type="text" name="nombre" required><br><br>
            
            <label>Clave:</label><br>
            <input type="password" name="clave" required><br><br>
            
            <button type="submit">Guardar Usuario</button>
        </form>
        
        <br><br>
        <a href="usuarioservlet?accion=listar">Ver lista de usuarios</a>
    </body>
</html>