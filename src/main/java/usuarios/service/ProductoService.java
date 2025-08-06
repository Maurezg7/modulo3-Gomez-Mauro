package usuarios.service;

import java.util.List;
import usuarios.dao.ProductoDAO;
import usuarios.entity.Producto;

public class ProductoService {
    public static ProductoDAO productodao = new ProductoDAO();

    public List<Producto> listarProductos() {
        if (productodao.obtenerTodos().isEmpty()) {
            System.out.println("Todavía no hay productos registrados.");
        }
        return productodao.obtenerTodos();
    }

    public Producto buscarProductoPorId(int id) {
        Producto producto = productodao.obtenerPorId(id);
        if (producto == null) {
            System.out.println("Producto inexistente.");
        }
        return producto;
    }

    public boolean agregarProducto(Producto producto) {
        return productodao.crear(producto);
    }

    public boolean modificarProducto(Producto producto) {
        return productodao.actualizar(producto);
    }

    public boolean eliminarProducto(int id) {
        Producto producto = productodao.obtenerPorId(id);
        if (producto == null) {
            System.out.println("Producto inexistente.");
            return false;
        }
        return productodao.eliminar(id);
    }
}
