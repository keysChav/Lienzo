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
	
	public int getIdComision() {
		return idComision;
	}
	public void setIdComision(int idComision) {
		this.idComision = idComision;
	}
	public int getFkidServicio() {
		return fkidServicio;
	}
	public void setFkidServicio(int fkidServicio) {
		this.fkidServicio = fkidServicio;
	}
	public int getFkidCliente() {
		return fkidCliente;
	}
	public void setFkidCliente(int fkidCliente) {
		this.fkidCliente = fkidCliente;
	}
	public String getNombreComision() {
		return nombreComision;
	}
	public void setNombreComision(String nombreComision) {
		this.nombreComision = nombreComision;
	}
	public long getPrecio() {
		return precio;
	}
	public void setPrecio(long precio) {
		this.precio = precio;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public LocalDate getFechaEntrega() {
		return fechaEntrega;
	}
	public void setFechaEntrega(LocalDate fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}
	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public LocalDate getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Enum getEstado() {
		return estado;
	}
	public void setEstado(Enum estado) {
		this.estado = estado;
	}
	public int getNumeroCuotas() {
		return numeroCuotas;
	}
	public void setNumeroCuotas(int numeroCuotas) {
		this.numeroCuotas = numeroCuotas;
	}
}
