package usuarios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import static usuarios.util.connection.getConecction;

import usuarios.entity.User;

public class UserDAO implements IUserDAO{

    @Override
    public List<User> listarUsuarios() {
        List<User> users = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection conn = getConecction();
        var sql = "SELECT * FROM user order by id";
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()){
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                users.add(user);
            }
        }catch (Exception e){
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        finally {
            try{
                conn.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return users;
    }

    @Override
    public boolean buscarUsuarioPorId(User user) {
        PreparedStatement ps;
        ResultSet rs;
        var conn = getConecction();
        var sql = "SELECT * FROM user WHERE id = ?";
        try{
            ps = conn.prepareStatement(sql);
            ps.setInt(1, user.getId());
            rs = ps.executeQuery();
            if(rs.next()){
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                return true;
            }
        }catch (Exception e){
            System.out.println("Error al recuperar usuario por id: " + e.getMessage());
        }finally {
            try {
                conn.close();
            }catch (Exception e){
                System.out.println("Error al cerrrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean agregarUsuario(User user) {
        PreparedStatement ps;
        Connection conn = getConecction();
        String sql = "INSERT INTO user(username, email, password)" + "VALUES (?, ?, ?)";
        try{
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.execute();
            return true;
        }catch (Exception e){
            System.out.println("Error al agregar usuario: " + e.getMessage());
        }finally{
            try{
                conn.close();
            }catch(Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean modificarUsuario(User user) {
        PreparedStatement ps;
        Connection conn = getConecction();
        var sql = "UPDATE user SET username=?, email=?, password=?" + " WHERE id = ?";
        try{
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setInt(4, user.getId());
            ps.execute();
            return true;
        }catch (Exception e){
            System.out.println("Error al modificar usuario: " + e.getMessage());
        }finally {
            try{
                conn.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean eliminarUsuario(User user) {
        PreparedStatement ps;
        Connection conn = getConecction();
        String sql = "DELETE FROM user WHERE id = ?";
        try{
            ps = conn.prepareStatement(sql);
            ps.setInt(1, user.getId());
            ps.execute();
            return true;
        }catch (Exception e){
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }finally {
            try{
                conn.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

}
