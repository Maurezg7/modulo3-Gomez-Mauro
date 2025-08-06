package usuarios.presentation;

import java.util.Scanner;
import usuarios.entity.User;
import usuarios.service.UserService;

public class UserPresentation {
    public void userPresentation(){
        var salir = false;
        var consola = new Scanner(System.in);
        UserService userService = new UserService();
        while(!salir){
            try{
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpciones(consola, opcion, userService);
            }catch (Exception e){
                System.out.println("Error al ejecutar opciones: " + e.getMessage());
            }
        }
    }

    private int mostrarMenu(Scanner consola){
        System.out.print("""
                *** GESTOR USUARIOS APP ***
                1. Listar usuarios
                2. Buscar usuario
                3. Agregar usuario
                4. Modificar usuario
                5. Eliminar usuario
                6. Salir
                Elije una opcion:\s""");
        return Integer.parseInt(consola.nextLine());
    }

    private boolean ejecutarOpciones(Scanner consola, int opcion, UserService user){
        var salir = false;
        switch (opcion){
            case 1 -> {
                // Listar usuarios
                System.out.println("---Listado de usuarios---");
                var usuarios = user.listarUsuarios();
                usuarios.forEach(System.out::println);
            }
            case 2 -> {
                // Buscar usuario por IO
                System.out.print("Introduce el id del usuario: ");
                var idUsuario = Integer.parseInt(consola.nextLine());
                var usuario = new User(idUsuario);
                var encontrado = user.buscarUsuarioPorId(usuario);
                if(encontrado){
                    System.out.println("Usuario encontrado: " + usuario);
                }else{
                    System.out.println("Usuario no encontrado: " + usuario);
                }
            }
            case 3 -> {
                // Agregar usuario
                System.out.println("--- Agregar Usuario ---");
                System.out.print("Nombre de usuario: ");
                var username = consola.nextLine();
                System.out.print("Correo Electronico: ");
                var email = consola.nextLine();
                System.out.print("Contraseña: ");
                var password = consola.nextLine();

                var usuario = new User(username, email, password);
                var agregado = user.agregarUsuario(usuario);
                if(agregado){
                    System.out.println("Usuario agregado: " + usuario);
                }else{
                    System.out.println("Usuario no agregado: " + usuario);
                }
            }
            case 4 -> {
                // Modificar usuario
                System.out.println("--- Modificar Usuario ---");
                System.out.print("ID Usuario: ");
                var idUser = Integer.parseInt(consola.nextLine());
                System.out.print("Nombre de usuario: ");
                var username = consola.nextLine();
                System.out.print("Correo electronico: ");
                var email = consola.nextLine();
                System.out.print("Contraseña: ");
                var password = consola.nextLine();

                var usuario = new User(idUser, username, email, password);
                var modificado = user.modificarUsuario(usuario);
                if(modificado){
                    System.out.println("Usuario modificado: " + usuario);
                }else{
                    System.out.println("No se pudo modificar usuario: " + usuario);
                }
            }
            case 5 -> {
                // Eliminar usuario
                System.out.println("--- Eliminar Usuario ---");
                System.out.print("ID Usuario: ");
                var idUser = Integer.parseInt(consola.nextLine());
                var usuario = new User(idUser);
                var eliminado = user.eliminarUsuario(usuario);
                if(eliminado){
                    System.out.println("Usuario eliminado: " + usuario);
                }else{
                    System.out.println("No se elimino usuario: " + usuario);
                }
            }
            case 6 -> {
                System.out.println("Hasta pronto. Programa creado by Mauro Leonel Gomez");
                salir = true;
            }
            default -> System.out.println("Opcion no reconocida: " + opcion);
        }
        return salir;
    }
}
