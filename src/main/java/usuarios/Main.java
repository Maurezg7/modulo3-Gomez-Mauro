package usuarios;

import usuarios.presentation.UserPresentation;

/* 
 * @OpenAPIDefinition(
 *     info = @Info(
 *         title = "API de Usuarios",
 *         version = "1.0",
 *         description = "API para gestionar usuarios"
 *     ),
 *     servers = @Server(url = "http://localhost:8080/usuarios")
 * )
*/
//@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        UserPresentation programa = new UserPresentation();
        programa.userPresentation();
    }
}