package dao.usuario;

public class usuario {
	
	private int id_usuario;
	private String nombre_usuario;
	private String password_hash;
	
	public usuario() {
	}
	
	public usuario(int id_usuario, String nombre_usuario, String password_hash) {
		this.id_usuario = id_usuario;
		this.nombre_usuario = nombre_usuario;
		this.password_hash = password_hash;
	}
	
	public usuario(String nombre_usuario, String password_hash) {
		this.nombre_usuario = nombre_usuario;
		this.password_hash = password_hash;
	}

	public int getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(int id_usuario) {
		this.id_usuario = id_usuario;
	}

	public String getNombre_usuario() {
		return nombre_usuario;
	}

	public void setNombre_usuario(String nombre_usuario) {
		this.nombre_usuario = nombre_usuario;
	}

	public String getPassword_hash() {
		return password_hash;
	}

	protected void setPassword_hash(String password_hash) {
		this.password_hash = password_hash;
	}
	
	
	
}
