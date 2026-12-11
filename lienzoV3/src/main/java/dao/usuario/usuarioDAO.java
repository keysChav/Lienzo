package dao.usuario;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface usuarioDAO {
	void crearUsuario(usuario usuario) throws SQLException;
	public boolean actualizarUsuario(usuario usuario) throws SQLException;
	public boolean borrarUsuario(usuario usuario) throws SQLException;
	public Optional<usuario> obtenerPorId(usuario usuario) throws SQLException;
	List<usuario> mostrarTodos(usuario usuario) throws SQLException;
	

}
