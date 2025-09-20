package modelo;

import utils.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
public class UsuarioDAO {
    
    // CREATE - Crear usuario
    public boolean crearUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre, email, telefono) VALUES (?, ?, ?)";
        
        try (Connection conexion = ConexionBD.getConexion();
             PreparedStatement stmt = conexion.prepareStatement(sql)) {
            
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            
            int filasAfectadas = stmt.executeUpdate();
            System.out.println(" Usuario creado exitosamente");
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println(" Error al crear usuario: " + e.getMessage());
            return false;
        }
    }
    
    // READ - Obtener todos los usuarios
    public List<Usuario> obtenerTodosLosUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY nombre";
        
        try (Connection conexion = ConexionBD.getConexion();
             PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                usuario.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                
                usuarios.add(usuario);
            }
            
            System.out.println(" Se obtuvieron " + usuarios.size() + " usuarios");
            
        } catch (SQLException e) {
            System.err.println(" Error al obtener usuarios: " + e.getMessage());
        }
        
        return usuarios;
    }
    
    // READ - Obtener usuario por ID
    public Usuario obtenerUsuarioPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        
        try (Connection conexion = ConexionBD.getConexion();
             PreparedStatement stmt = conexion.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                usuario.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                
                System.out.println(" Usuario encontrado: " + usuario.getNombre());
                return usuario;
            }
            
        } catch (SQLException e) {
            System.err.println(" Error al buscar usuario: " + e.getMessage());
        }
        
        return null;
    }
    
    // UPDATE - Actualizar usuario
    public boolean actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre = ?, email = ?, telefono = ? WHERE id = ?";
        
        try (Connection conexion = ConexionBD.getConexion();
             PreparedStatement stmt = conexion.prepareStatement(sql)) {
            
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            stmt.setInt(4, usuario.getId());
            
            int filasAfectadas = stmt.executeUpdate();
            System.out.println(" Usuario actualizado exitosamente");
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println(" Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE - Eliminar usuario
    public boolean eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        
        try (Connection conexion = ConexionBD.getConexion();
             PreparedStatement stmt = conexion.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int filasAfectadas = stmt.executeUpdate();
            System.out.println(" Usuario eliminado exitosamente");
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println(" Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
    

    public List<Usuario> search(String query) {
        if (query == null || query.trim().isEmpty()) return obtenerTodosLosUsuarios();
        String q = query.toLowerCase();
        return obtenerTodosLosUsuarios().stream()
                .filter(u -> u.getNombre().toLowerCase().contains(q)
                          || u.getEmail().toLowerCase().contains(q))
                .map(this::cloneUser)
                .collect(Collectors.toList());
    }

     private Usuario cloneUser(Usuario u) {
        return new Usuario(u.getNombre(), u.getEmail(), u.getTelefono());
    }

    // Método para probar el DAO
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();
        
        // Probar obtener todos los usuarios
        System.out.println(" Probando DAO...");
        List<Usuario> usuarios = dao.obtenerTodosLosUsuarios();
        
        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }
}
 

