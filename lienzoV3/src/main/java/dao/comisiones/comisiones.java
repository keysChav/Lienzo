package dao.comisiones;

import java.time.LocalDate;

public class comisiones {

	private int idComision;
	private int fkidServicio;
	private int fkidCliente;
	private String nombreComision;
	private long precio;
	private String descripcion;
	private LocalDate fechaEntrega;
	private LocalDate fechaRegistro;
	private LocalDate fechaInicio;
	private Enum estado;
	private int numeroCuotas;
	
	
}
