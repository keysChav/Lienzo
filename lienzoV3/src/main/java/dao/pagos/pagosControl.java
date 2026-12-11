package dao.pagos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import conexion.conexion;

public class pagosControl implements pagosInterface {

	@Override
	public void crearPago(pagos pago) throws SQLException {
		String SQL = "insert into pagos(monto_centavos,fecha_de_abono,tipo_de_abono,nota,fk_id_comision) values (?,?,?,?,?)";
		try(Connection connection = new conexion().conectar()){
			PreparedStatement pstmt = connection.prepareStatement(SQL,Statement.RETURN_GENERATED_KEYS);
			pstmt.setLong(1, pago.getMonto_centavos());
			pstmt.setDate(2, java.sql.Date.valueOf(pago.getFecha_de_abono()));
			pstmt.setString(3, pago.getTipo_de_abono());
			pstmt.setString(4, pago.getNota());
			try(ResultSet generatedKeys = pstmt.getGeneratedKeys()){
				if(generatedKeys.next()) {
					pago.setId_pago(generatedKeys.getInt(1));
				}
			}
		}
	}

	@Override
	public boolean actualizarPago(pagos pago) throws SQLException {
		String sql ="UPDATE pagos SET monto_centavos = ?, fecha_de_abono = ?, tipo_de_abono = ?, nota = ? WHERE id = ?";
		try (Connection conn = new conexion().conectar()){
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setLong(1, pago.getMonto_centavos());
			pstmt.setDate(2, java.sql.Date.valueOf(pago.getFecha_de_abono()));
			pstmt.setString(3, pago.getTipo_de_abono());
			pstmt.setString(4, pago.getNota());
			
			return pstmt.executeUpdate() > 0;
		}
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
