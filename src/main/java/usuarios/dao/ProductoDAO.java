package usuarios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import static usuarios.util.connection.getConecction;

import usuarios.entity.Producto;

public class ProductoDAO implements IProductoDAO {

    @Override
    public boolean crear(Producto producto) {
        PreparedStatement ps;
        Connection conn = getConecction();
        String sql = "INSERT INTO producto(nombre, precio, stock) VALUES (?, ?, ?)";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar producto: " + e.getMessage());
        } finally {
            try {
                conn.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public Producto obtenerPorId(int id) {
        PreparedStatement ps;
        ResultSet rs;
        Connection conn = getConecction();
        String sql = "SELECT * FROM producto WHERE id = ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                Producto producto = new Producto();
                producto.setId(rs.getInt("id"));
                producto.setNombre(rs.getString("nombre"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
                return producto;
            }
        } catch (Exception e) {
            System.out.println("Error al recuperar producto por id: " + e.getMessage());
        } finally {
            try {
                conn.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return null;
    }

    @Override
    public List<Producto> obtenerTodos() {
        List<Producto> productos = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection conn = getConecction();
        String sql = "SELECT * FROM producto ORDER BY id";
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Producto producto = new Producto();
                producto.setId(rs.getInt("id"));
                producto.setNombre(rs.getString("nombre"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
                productos.add(producto);
            }
        } catch (Exception e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        } finally {
            try {
                conn.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return productos;
    }

    @Override
    public boolean actualizar(Producto producto) {
        PreparedStatement ps;
        Connection conn = getConecction();
        String sql = "UPDATE producto SET nombre=?, precio=?, stock=? WHERE id=?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.setInt(4, producto.getId());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al modificar producto: " + e.getMessage());
        } finally {
            try {
                conn.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        PreparedStatement ps;
        Connection conn = getConecction();
        String sql = "DELETE FROM producto WHERE id = ?";
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
        } finally {
            try {
                conn.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }
}
