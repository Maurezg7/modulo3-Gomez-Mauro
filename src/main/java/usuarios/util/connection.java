package usuarios.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class connection {
    public static Connection getConecction(){
        Connection connection = null;
        String basedatos = "users";
        String url = "jdbc:mysql://localhost:3306/" + basedatos;
        String user = "root";
        String password = "Kingmaster7+";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return connection;
    }
}
