// Indica el paquete donde se almacena la clase.
// Pertenece a la capa de modelo del proyecto.
package com.mycompany.sistema_inventarios.modelo;

// Clase Producto.
// Representa la entidad usuario dentro de la aplicación.
// Cada objeto de esta clase corresponde a un registro de la tabla productos.
public class usuario {

    // Atributo que almacena el identificador único del usuario.
    // Corresponde a la columna id_producto de la base de datos.
    private int idproducto;

    // Atributo que almacena el nombre del usuario comercial.
    // Corresponde a la columna nombre de la tabla productos.
    private String nombre;

    // Atributo que almacena la descripción o detalles del artículo.
    // Corresponde a la columna descripcion de la tabla productos.
    private String descripcion;

    // Atributo que almacena las unidades disponibles en bodega.
    // Corresponde a la columna cantidad de la tabla productos.
    private int cantidad;

    // Atributo que almacena el precio unitario del artículo.
    // Corresponde a la columna precio de la tabla productos.
    private double precio;

    // Constructor vacío.
    // Permite crear objetos sin enviar información inicial.
    // Es útil cuando se cargan datos posteriormente mediante setters.
    public usuario() {
    }

    // Constructor completo.
    // Permite crear un objeto con todos sus atributos.
    // Se utiliza normalmente cuando se recuperan datos de la base de datos.
    public usuario(int idproducto, String nombre, String descripcion, int cantidad, double precio) {
        this.idproducto = idproducto; // Asigna el valor recibido al atributo idProducto
        this.nombre = nombre;         // Asigna el valor recibido al atributo nombre
        this.descripcion = descripcion; // Asigna el valor recibido al atributo descripcion
        this.cantidad = cantidad;     // Asigna el valor recibido al atributo cantidad
        this.precio = precio;         // Asigna el valor recibido al atributo precio
    }

    // Constructor sin id.
    // Se utiliza cuando se registra un nuevo usuario en el inventario.
    // El id no se envía porque MySQL lo genera automáticamente como autoincremental.
    public usuario(String nombre, String descripcion, int cantidad, double precio) {
        this.nombre = nombre;         // Asigna el nombre de la caja de texto al atributo nombre
        this.descripcion = descripcion; // Asigna la descripción ingresada al atributo descripcion
        this.cantidad = cantidad;     // Asigna las existencias iniciales al atributo cantidad
        this.precio = precio;         // Asigna el valor monetario al atributo precio
    }

    // Método getter para idProducto.
    // Permite obtener el valor almacenado en el atributo idProducto.
    public int getIdproducto() {
        return idproducto; // Retorna el identificador actual
    }

    // Método setter para idProducto.
    // Permite modificar el valor del atributo idProducto.
    public void setIdproducto(int idproducto) {
        this.idproducto = idproducto; // Reemplaza el id con el parámetro recibido
    }

    // Método getter para nombre.
    // Permite consultar el nombre del usuario de inventario.
    public String getNombre() {
        return nombre; // Retorna la cadena del nombre
    }

    // Método setter para nombre.
    // Permite modificar el nombre del artículo.
    public void setNombre(String nombre) {
        this.nombre = nombre; // Reemplaza el nombre anterior por el nuevo
    }

    // Método getter para descripcion.
    // Permite consultar las especificaciones del artículo.
    public String getDescripcion() {
        return descripcion; // Retorna el texto descriptivo
    }

    // Método setter para descripcion.
    // Permite actualizar la descripción en el objeto.
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion; // Asigna el nuevo texto al atributo
    }

    // Método getter para cantidad.
    // Permite verificar el stock disponible en bodega.
    public int getCantidad() {
        return cantidad; // Retorna las unidades enteras
    }

    // Método setter para cantidad.
    // Permite actualizar el stock tras compras o ventas.
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad; // Modifica el valor numérico de la cantidad
    }

    // Método getter para precio.
    // Permite consultar el valor de venta del usuario.
    public double getPrecio() {
        return precio; // Retorna el valor decimal del precio
    }

    // Método setter para precio.
    // Permite ajustar el precio del usuario.
    public void setPrecio(double precio) {
        this.precio = precio; // Actualiza el valor decimal del precio
    }
}