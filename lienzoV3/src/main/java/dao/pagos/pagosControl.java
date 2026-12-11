package dao.pagos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import org.sqlite.SQLiteException;

import conexion.conexion;

public class pagosControl implements pagosInterface {

	@Override
	public void crearPago(pagos pago) throws SQLiteException {
		String SQL = "insert into pagos(monto_centavos,fecha_de_abono,tipo_de_abono,nota,fk_id_comision) values (?,?,?,?,?)";
		try(Connection connection = new conexion().conectar()){
			PreparedStatement pstmt = connection.prepareStatement(SQL,Statement.RETURN_GENERATED_KEYS);
			pstmt.setLong(1, pago.getMonto_centavos());
			
			
		}catch(SQLException e) {
			
		}
	}

	@Override
	public boolean actualizarPago(pagos pago) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean eliminarPago(pagos pago) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<pagos> mostrarPagos() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<pagos> obtenerPorId() throws SQLException {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	

}
