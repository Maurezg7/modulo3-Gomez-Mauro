package usuarios.dao;

import java.util.List;

import usuarios.entity.Producto;

public interface IProductoDAO {
    boolean crear(Producto producto);
    Producto obtenerPorId(int id);
    List<Producto> obtenerTodos();
    boolean actualizar(Producto producto);
    boolean eliminar(int id);
}
