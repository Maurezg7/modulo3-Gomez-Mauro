package usuarios.controller;

import java.util.List;
import usuarios.dao.ProductoDAO;
import usuarios.entity.Producto;

//@RestController
//@RequestMapping("/productos")
//@Tag(name = "Productos", description = "Operaciones relacionadas con los productos")
public class ProductiController {
    public static ProductoDAO productodao = new ProductoDAO();

    /**
     * @operation summary = "Listar productos"
     * @get /productos
     * @apiResponse responseCode = "200", description = "Lista de productos"
     * @apiResponse responseCode = "204", description = "No hay productos registrados"
     */
    public List<Producto> listarProductos() {
        if (productodao.obtenerTodos().isEmpty()) {
            System.out.println("Todavía no hay productos registrados.");
        }
        return productodao.obtenerTodos();
    }

    /**
     * @operation summary = "Buscar producto por ID"
     * @get /productos/{id}
     * @parameter name = "id", description = "ID del producto a consultar"
     * @apiResponse responseCode = "200", description = "Producto encontrado"
     * @apiResponse responseCode = "404", description = "Producto no encontrado"
     */
    public Producto buscarProductoPorId(int id) {
        Producto producto = productodao.obtenerPorId(id);
        if (producto == null) {
            System.out.println("Producto inexistente.");
        }
        return producto;
    }

    /**
     * @operation summary = "Agregar producto"
     * @post /productos
     * @parameter name = "producto", description = "Producto a agregar"
     * @apiResponse responseCode = "201", description = "Producto agregado exitosamente"
     * @apiResponse responseCode = "400", description = "Error al agregar producto"
     */
    public boolean agregarProducto(Producto producto) {
        return productodao.crear(producto);
    }

    //@Operation(summary = "Modificar producto")
    //@PutMapping("/productos")
    //@ApiResponse(responseCode = "200", description = "Producto modificado exitosamente")
    //@ApiResponse(responseCode = "400", description = "Error al modificar producto")
    //@PUT
    //@Path("/productos")
    public boolean modificarProducto(Producto producto /*@Parameter(description = "Producto a modificar")*/) {
        return productodao.actualizar(producto);
    }

    //@Operation(summary = "Eliminar producto")
    //@DeleteMapping("/productos/{id}")
    //@ApiResponse(responseCode = "200", description = "Producto eliminado exitosamente")
    //@ApiResponse(responseCode = "404", description = "Producto no encontrado")
    //@DELETE
    //@Path("/{id}")
    public boolean eliminarProducto(int id /*@Parameter(description = "ID del producto a eliminar") @PathVariable int id*/) {
        Producto producto = productodao.obtenerPorId(id);
        if (producto == null) {
            System.out.println("Producto inexistente.");
            return false;
        }
        return productodao.eliminar(id);
    }
}
