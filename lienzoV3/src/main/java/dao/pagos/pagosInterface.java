package dao.pagos;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


public interface pagosInterface {
	
	public void crearPago(pagos pago) throws SQLException;
	public boolean actualizarPago(pagos pago) throws SQLException;
	public boolean eliminarPago (pagos pago) throws SQLException;
	public List<pagos> mostrarPagos() throws SQLException;
	public Optional<pagos> obtenerPorId() throws SQLException;
	
}
