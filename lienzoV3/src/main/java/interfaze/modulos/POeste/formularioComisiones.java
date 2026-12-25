package interfaze.modulos.POeste;

import java.awt.Dimension;
import java.time.LocalDate;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

import net.miginfocom.swing.MigLayout;

public class formularioComisiones extends JPanel {

	private JTextField txtNombre = new JTextField();
	private JTextField txtPrecio = new JTextField();
	private JTextField txtFnumCuotas = new JTextField();
	private JComboBox<String> cmbEstado = new JComboBox<String>()  ;
	private DatePicker fechaEntrega;
	private DatePicker fechaRegistro;
	private JButton btnGuardar = new JButton("Guardar");
	private JButton btnCancelar = new JButton("Cancelar");
	private JButton btnCerrar = new JButton("X");
	private JTextArea JTADescripcion = new JTextArea(); 

	public formularioComisiones() {
		setLayout(new MigLayout("insets 15", "[195.00,grow,fill]", "[][][][][][][][][][][][][][][31.00,grow][30.00,grow][]"));

		add(new JLabel("Crear Comisiones"), "flowx,cell 0 0");
		add(btnCerrar, "cell 0 0");

		add(new JLabel("Nombre de comision"), "cell 0 1");
		add(txtNombre, "cell 0 2,growx");

		add(new JLabel("Precio"), "cell 0 3");
		add(txtPrecio, "cell 0 4,growx");

		add(new JLabel("Numero de cuotas"), "cell 0 5");
		add(txtFnumCuotas, "cell 0 6,growx");

		add(new JLabel("Estado"), "cell 0 7");
		add(cmbEstado, "cell 0 8,growx");

		add(new JLabel("Fecha de Entrega"), "cell 0 9");
		DatePickerSettings settingsEntrega = new DatePickerSettings(Locale.of("es", "MX"));
		settingsEntrega.setFormatForDatesCommonEra("dd/MM/yyyy");
		fechaEntrega = new DatePicker(settingsEntrega);
		fechaEntrega.setDate(LocalDate.now());
		add(fechaEntrega, "cell 0 10,growx");
		
		add(new JLabel("Fecha de Registro"),"cell 0 11");
		DatePickerSettings settingsRegistro = new DatePickerSettings(Locale.of("es","MX"));
		fechaRegistro = new DatePicker(settingsRegistro);
		fechaRegistro.setDate(LocalDate.now());
		add(fechaRegistro,"cell 0 12");
		fechaRegistro.setEnabled(false);

		add(new JLabel("Descripcion"),"cell 0 13");
		JTADescripcion.setLineWrap(true);
		JTADescripcion.setWrapStyleWord(true);
		add(JTADescripcion,"cell 0 14 1 2,grow");
		
		add(btnGuardar, "cell 0 16,growx");
		add(btnCancelar, "cell 0 16,growx");
		btnCerrar.setPreferredSize(new Dimension(30, 23));
		btnCerrar.setMinimumSize(new Dimension(30, 23));
		btnCerrar.setMaximumSize(new Dimension(30, 23));
		
		cmbEstado.insertItemAt("a", 0);
		
	}

	public void limpiar() {
		txtNombre.setText("");
		txtPrecio.setText("");
		txtFnumCuotas.setText("");
		cmbEstado.setSelectedIndex(0);
		fechaEntrega.setDate(LocalDate.now());
	}

	public String getNombre() { 
		return txtNombre.getText().trim(); 
	}
	
	public String getPrecioTexto() { 
		return txtPrecio.getText().trim(); 
	}
	
	public String getNumCuotasTexto() { 
		return txtFnumCuotas.getText().trim(); 
	}
	
	public String getEstado() { 
		return (String) cmbEstado.getSelectedItem(); 
	}
	
	public LocalDate getFechaEntrega() { 
		return fechaEntrega.getDate(); 
	}
	
	public JButton getBtnGuardar() { 
		return btnGuardar; 
	}
	
	public JButton getBtnCancelar() { 
		return btnCancelar; 
	}
}