package dao.comisiones;

import java.time.LocalDate;

public class comisiones {

	private int id_comision;
	private int fk_id_servicio;
	private int fk_id_cliente;
	private String nombre_comision;
	private long precio_centavos;
	private String descripcion;
	private LocalDate fechae_entrega;
	private LocalDate fecha_registro;
	private String estado;
	private int numero_cuotas;
	
	public comisiones(int id_comision) {
		
	}
	
	public comisiones() {
		
	}

	public int getId_comision() {
		return id_comision;
	}
	public void setId_comision(int id_comision) {
		this.id_comision = id_comision;
	}
	public int getFk_id_servicio() {
		return fk_id_servicio;
	}
	public void setFk_id_servicio(int fk_id_servicio) {
		this.fk_id_servicio = fk_id_servicio;
	}
	public int getFk_id_cliente() {
		return fk_id_cliente;
	}
	public void setFk_id_cliente(int fk_id_cliente) {
		this.fk_id_cliente = fk_id_cliente;
	}
	public String getNombre_comision() {
		return nombre_comision;
	}
	public void setNombre_comision(String nombre_comision) {
		this.nombre_comision = nombre_comision;
	}
	public long getPrecio_centavos() {
		return precio_centavos;
	}
	public void setPrecio_centavos(long precio_centavos) {
		this.precio_centavos = precio_centavos;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public LocalDate getFechae_entrega() {
		return fechae_entrega;
	}
	public void setFechae_entrega(LocalDate fechae_entrega) {
		this.fechae_entrega = fechae_entrega;
	}
	public LocalDate getFecha_registro() {
		return fecha_registro;
	}
	public void setFecha_registro(LocalDate fecha_registro) {
		this.fecha_registro = fecha_registro;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public int getNumero_cuotas() {
		return numero_cuotas;
	}
	public void setNumero_cuotas(int numero_cuotas) {
		this.numero_cuotas = numero_cuotas;
	}
	
	
	
}
