package com.mycompany.sistema_inventarios.dao;

import com.mycompany.sistema_inventarios.conexion.conexionBD;
import com.mycompany.sistema_inventarios.modelo.usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class usuarioDAO {

    // 1. INSERTAR (CREATE)
    public boolean insertar(usuario p) {
        String sql = "INSERT INTO usuario (nombre, clave) VALUES (?, ?)";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion()); // Guarda la clave en el campo descripción
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. LISTAR (READ ALL) - ¡AQUÍ ESTABA EL ERROR!
    public List<usuario> listar() {
        List<usuario> lista = new ArrayList<>(); // Se inicializa SIEMPRE para evitar el NullPointerException
        String sql = "SELECT * FROM usuario";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                usuario p = new usuario();
                p.setIdproducto(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("clave")); // Mapea clave de la BD a descripción
                p.setCantidad(0);
                p.setPrecio(0.0);
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
            e.printStackTrace();
        }
        return lista; // Si falla, ahora devuelve la lista vacía en lugar de 'null'
    }

    // 3. BUSCAR POR ID (READ ONE)
    public usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario p = new usuario();
                    p.setIdproducto(rs.getInt("id"));
                    p.setNombre(rs.getString("nombre"));
                    p.setDescripcion(rs.getString("clave"));
                    p.setCantidad(0);
                    p.setPrecio(0.0);
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // 4. ACTUALIZAR (UPDATE)
    public boolean actualizar(usuario p) {
        String sql = "UPDATE usuario SET nombre = ?, clave = ? WHERE id = ?";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setInt(3, p.getIdproducto());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 5. ELIMINAR (DELETE)
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuario WHERE id = ?";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}