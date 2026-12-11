package dao.comisiones;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import dao.usuario.usuario;

public interface comisionesInterface {
	public void crearComision(comisiones comision) throws SQLException;
	public boolean actualizarComision(comisiones comision) throws SQLException;
	public boolean borrarComision(comisiones comision) throws SQLException;
	public Optional<comisiones> obtenerPorId(comisiones comision) throws SQLException;
	public List<comisiones> mostrarTodos(comisiones comision) throws SQLException;
}
