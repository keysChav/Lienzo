package interfaze.controladores;

import javax.swing.JOptionPane;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class fRegistroUsuario {
	
	@FXML
	private Button btnCancelar;
	
	@FXML
	private Button btnConf;
	
	@FXML
	private TextField txtFConfContrasena;
	
	@FXML
	private TextField txtFcontrasena;
	
	@FXML
	private TextField txtFIngresarUsuario; 
	
	
	
	@FXML
	private void onCrearUsuario() {
		
		
		
	}
	
	private void getDatos() {
		String usuario = txtFIngresarUsuario.getText();
		
	}
	
}
