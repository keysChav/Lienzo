package dao.pagos;

import java.time.LocalDate;

public class pagos {
	private int id_pago;
	private int fk_id_Comision;
	private long monto_centavos;
	private LocalDate fecha_de_abono;
	private String tipo_de_abono;
	private String nota;
	
	public pagos(int id_pago, long monto_centavos, LocalDate fecha_de_abono, String tipo_de_abono, String nota) {
		this.id_pago = id_pago;
		this.monto_centavos = monto_centavos;
		this.fecha_de_abono = fecha_de_abono;
		this.tipo_de_abono = tipo_de_abono;
		this.nota = nota;
	}
	
	public pagos(long monto_centavos, LocalDate fecha_de_abono, String tipo_de_abono, String nota) {
		this.monto_centavos = monto_centavos;
		this.fecha_de_abono = fecha_de_abono;
		this.tipo_de_abono = tipo_de_abono;
		this.nota = nota;
	}
	
	public int getId_pago() {
		return id_pago;
	}

	public void setId_pago(int id_pago) {
		this.id_pago = id_pago;
	}

	public int getFk_id_Comision() {
		return fk_id_Comision;
	}

	public void setFk_id_Comision(int fk_id_Comision) {
		this.fk_id_Comision = fk_id_Comision;
	}

	public long getMonto_centavos() {
		return monto_centavos;
	}

	public void setMonto_centavos(long monto_centavos) {
		this.monto_centavos = monto_centavos;
	}

	public LocalDate getFecha_de_abono() {
		return fecha_de_abono;
	}

	public void setFecha_de_abono(LocalDate fecha_de_abono) {
		this.fecha_de_abono = fecha_de_abono;
	}

	public String getTipo_de_abono() {
		return tipo_de_abono;
	}

	public void setTipo_de_abono(String tipo_de_abono) {
		this.tipo_de_abono = tipo_de_abono;
	}

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}
	
}
