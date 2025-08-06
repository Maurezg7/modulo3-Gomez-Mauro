package usuarios.controller;

import java.util.List;

import usuarios.dao.UserDAO;
import usuarios.entity.User;

//@RestController
//@RequestMapping("/usuarios")
//@Tag(name = "Usuarios", description = "Operaciones relacionadas con los usuarios")
public class UserController {
    public static UserDAO userdao = new UserDAO();

    //@Operation(summary = "Listar usuarios")
    //GetMapping("/usuarios")
    //@ApiResponse(responseCode = "200", description = "Lista de usuarios")
    //@ApiResponse(responseCode = "204", description = "No hay usuarios registrados")
    //@GET
    //@Path("/usuarios")
    public List<User> listarUsuarios(){
        if(userdao.listarUsuarios().isEmpty()){
            System.out.println("Todavia no hay usuarios registrados.");
        }
        return userdao.listarUsuarios();
    }
    
    //@Operation(summary = "Buscar usuario por ID")
    //@GetMapping("/usuarios/{id}")
    //@ApiResponse(responseCode = "200", description = "Usuario encontrado")
    //@ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    //@GET
    //@Path("/{id}")
    public boolean buscarUsuarioPorId(User user /*@Parameter(description = id del usuario a consultar) @PathVariable int ID*/ ){
        if(userdao.buscarUsuarioPorId(user) == false){
            System.out.println("Usuario inexistente.");
        }
        return userdao.buscarUsuarioPorId(user);
    }

    //@Operation(summary = "Agregar usuario")
    //@PostMapping("/usuarios")
    //@ApiResponse(responseCode = "201", description = "Usuario agregado exitosamente")
    //@ApiResponse(responseCode = "400", description = "Error al agregar usuario")
    //@POST
    //@Path("/usuarios")
    public boolean agregarUsuario(User user /*@Parameter(description = "Usuario a agregar") @PathVariable int ID*/){
        return userdao.agregarUsuario(user);
    }

    //@Operation(summary = "Modificar usuario")
    //@PutMapping("/usuarios")
    //@ApiResponse(responseCode = "200", description = "Usuario modificado exitosamente")
    //@ApiResponse(responseCode = "400", description = "Error al modificar usuario")
    //@PUT
    //@Path("/usuarios")
    public boolean modificarUsuario(User user /*@Parameter(description = "Usuario a modificar") @PathVariable int ID*/){
        return userdao.modificarUsuario(user);
    }

    //@Operation(summary = "Eliminar usuario")
    //@DeleteMapping("/usuarios/{id}")
    //@ApiResponse(responseCode = "200", description = "Usuario eliminado exitosamente")
    //@ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    //@DELETE
    //@Path("/{id}")
    public boolean eliminarUsuario(User user /*@Parameter(description = "ID del usuario a eliminar") @PathVariable int ID*/){
        if(userdao.buscarUsuarioPorId(user) == false){
            System.out.println("Usuario inexistente.");
        }
        return userdao.eliminarUsuario(user);
    }
}
