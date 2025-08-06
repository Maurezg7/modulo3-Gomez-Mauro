package usuarios.service;

import java.util.List;

import usuarios.dao.UserDAO;
import usuarios.entity.User;

public class UserService {
    public static UserDAO userdao = new UserDAO();

    public List<User> listarUsuarios(){

        if(userdao.listarUsuarios().isEmpty()){
            System.out.println("Todavia no hay usuarios registrados.");
        }
        return userdao.listarUsuarios();
    }
    
    public boolean buscarUsuarioPorId(User user){
        if(userdao.buscarUsuarioPorId(user) == false){
            System.out.println("Usuario inexistente.");
        }
        return userdao.buscarUsuarioPorId(user);
    }

    public boolean agregarUsuario(User user){
        return userdao.agregarUsuario(user);
    }

    public boolean modificarUsuario(User user){
        return userdao.modificarUsuario(user);
    }

    public boolean eliminarUsuario(User user){
        if(userdao.buscarUsuarioPorId(user) == false){
            System.out.println("Usuario inexistente.");
        }
        return userdao.eliminarUsuario(user);
    }
}
