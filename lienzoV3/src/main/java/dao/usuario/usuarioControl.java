package dao.usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import conexion.conexion;
public class usuarioControl implements usuarioDAO {
	
	private conexion conn = new conexion(); 
	
	@Override
	public void crearUsuario(usuario usuario) throws SQLException {
		String sql ="INSERT INTO usuarios(nombre_usuario, password_hash) VALUES (?,?)";
		try (Connection conn = this.conn.conectar()){
			
			PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, usuario.getNombre_usuario());
			pstmt.setString(2, usuario.getPassword_hash());
			pstmt.executeUpdate();
			
			try(ResultSet generatedKeys = pstmt.getGeneratedKeys()){
				if(generatedKeys.next()) {
					usuario.setId_usuario(generatedKeys.getInt(1));
				}
			}
			
		}
	}

	@Override
	public boolean actualizarUsuario(usuario usuario) throws SQLException {
		String sql ="UPDATE usuario SET nombre_usuario = ?, password_hash = ? WHERE id = ?";
		try (Connection conn = this.conn.conectar()){
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, usuario.getNombre_usuario());
			pstmt.setString(2, usuario.getPassword_hash());
			
			return pstmt.executeUpdate() > 0;
		}
	}
		

	@Override
	public boolean borrarUsuario(usuario usuario) throws SQLException {
		String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
		try(Connection conn = this.conn.conectar()){
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, usuario.getId_usuario());
			return pstmt.executeUpdate() > 0;
		}
		
	}

	@Override
	public Optional<usuario> obtenerPorId(usuario usuario) throws SQLException {
		String sql = "SELECT FROM usuarios WHERE id_usuario = ?";
		try (Connection conn = this.conn.conectar();
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {
	            
	            pstmt.setInt(1, usuario.getId_usuario());
	            
	            try (ResultSet rs = pstmt.executeQuery()) {
	                if (rs.next()) {
	                    return Optional.of(mapearUsuario(rs));
	                }
	            }
	        }
	        return Optional.empty();
		
	}

	@Override
	public List<usuario> mostrarTodos() throws SQLException {
	    String sql = "SELECT * FROM usuarios";
	    List<usuario> lista = new ArrayList<>();

	    try (Connection conn = this.conn.conectar();
	         PreparedStatement pstmt = conn.prepareStatement(sql);
	         ResultSet rs = pstmt.executeQuery()) {

	        while (rs.next()) {
	            usuario u = new usuario();
	            u.setId_usuario(rs.getInt("id_usuario"));
	            u.setNombre_usuario(rs.getString("nombre_usuario"));
	            lista.add(u);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        throw e;
	    }

	    return lista;
	}
	
	private usuario mapearUsuario(ResultSet rs) throws SQLException {
        return new usuario(
            rs.getInt("id"),
            rs.getString("nombre"),
            rs.getString("contraseña")
        );
    }
	
}
