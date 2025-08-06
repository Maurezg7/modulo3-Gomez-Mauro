package usuarios.dao;

import java.util.List;

import usuarios.entity.User;

public interface IUserDAO {
    List<User> listarUsuarios();
    boolean buscarUsuarioPorId(User user);
    boolean agregarUsuario(User user);
    boolean modificarUsuario(User user);
    boolean eliminarUsuario(User user);
}
