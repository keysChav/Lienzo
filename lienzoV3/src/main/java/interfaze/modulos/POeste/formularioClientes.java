package interfaze.modulos.POeste;

import java.awt.Font;
import java.time.LocalDate;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

import net.miginfocom.swing.MigLayout;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class formularioClientes extends JPanel{
	private JTextField nombre;
	private JTextField direccion;
	private DatePicker fechaNacimiento;
	private DatePickerSettings fechaNacimientoSettings;
	private JTextField nombreUsuarioRedSocial;
	private JComboBox<String> RedesSociales;
	private JTextField emailPrincipal;
	private JTextField emailAlterno;
	private JTextField emailAlternoDos;
	private JComboBox<String> tipoCliente;
	private DatePicker fechaDeRegistro;
	private JButton btnAgregarRedSocial;
	private JButton confirmar;
	private JButton cancelar;
	
	private List<JComponent> Componentes;
	private JPanel panelInfo;
	private JScrollPane scrollPane;
	private JPanel panelInfoContacto;
	private JLabel lblRedSocial;
	
	public formularioClientes() {
		Componentes = new ArrayList<JComponent>();
		nombre = new JTextField();
		confirmar = new JButton();
		cancelar = new JButton();
		DatePickerSettings configTiempo = new DatePickerSettings(Locale.of("es", "MX"));
		fechaDeRegistro = new DatePicker(configTiempo);
		fechaDeRegistro.setEnabled(false);
		
		setLayout(new MigLayout("", "[42.00][109.00,grow][173.00][]", "[][][][44.00,grow][28.00]"));
		add(new JLabel("Nuevo cliente"),"cell 1 0");
		fechaNacimiento = new DatePicker(fechaNacimientoSettings);
		tipoCliente = new JComboBox<String>();
		
		panelInfo = new JPanel();
		add(panelInfo, "cell 1 1 2 1,grow");
		panelInfo.setLayout(new MigLayout("", "[15.00][150.00][150.00][]", "[][][][][]"));
		
		//Informacion del cliente
		panelInfo.add(new JLabel("Datos del cliente"),"cell 1 0");
		panelInfo.add(new JLabel("nombre"),"cell 1 1");
		JLabel label = new JLabel("Direccion");
		panelInfo.add(label,"cell 2 1");
		direccion = new JTextField();
		panelInfo.add(direccion,"cell 2 2,grow");
		JLabel label_1 = new JLabel("Fecha de Nacimiento");
		panelInfo.add(label_1,"cell 1 3");
		JLabel label_2 = new JLabel("Tipo de cliente");
		panelInfo.add(label_2,"cell 2 3");
		
		panelInfo.add(tipoCliente,"cell 2 4,grow");
		panelInfo.add(fechaNacimiento,"cell 1 4,grow");
		panelInfo.add(nombre,"cell 1 2,grow");
		
		//Informacion de contacto
		JLabel label_3 = new JLabel("Informacion de contacto");
		add(label_3,"cell 1 2");
		
		scrollPane = new JScrollPane();
		add(scrollPane, "cell 1 3 2 1,grow");
		
		panelInfoContacto = new JPanel();
		scrollPane.setViewportView(panelInfoContacto);
		panelInfoContacto.setLayout(new MigLayout("", "[20.00][100.00][100.00][100.00]"));
		JLabel label_4 = new JLabel("Email principal");
		panelInfoContacto.add(label_4,"cell 1 1");
		JLabel label_5 = new JLabel("Email secundario");
		panelInfoContacto.add(label_5,"cell 2 1");
		JLabel label_6 = new JLabel("Email terciario");
		panelInfoContacto.add(label_6,"cell 3 1");
		
		emailPrincipal = new JTextField();
		panelInfoContacto.add(emailPrincipal,"cell 1 2,grow");
		emailAlterno = new JTextField();
		panelInfoContacto.add(emailAlterno,"cell 2 2,grow");
		emailAlternoDos = new JTextField();
		panelInfoContacto.add(emailAlternoDos,"cell 3 2,grow");
		JLabel label_7 = new JLabel("Nombre de usuario");
		panelInfoContacto.add(label_7,"cell 1 4");
		
		lblRedSocial = new JLabel("Red social");
		panelInfoContacto.add(lblRedSocial, "cell 2 4");
		
		nombreUsuarioRedSocial = new JTextField();
		panelInfoContacto.add(nombreUsuarioRedSocial,"flowx,cell 1 5,grow");
		RedesSociales = new JComboBox<String>();
		panelInfoContacto.add(RedesSociales,"flowx,cell 2 5,grow");
		
		btnAgregarRedSocial = new JButton();
		btnAgregarRedSocial.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		
		btnAgregarRedSocial.setText("+");
		btnAgregarRedSocial.setPreferredSize(new Dimension(33, 20));
		btnAgregarRedSocial.setMinimumSize(new Dimension(33, 20));
		btnAgregarRedSocial.setMaximumSize(new Dimension(33, 20));
		btnAgregarRedSocial.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panelInfoContacto.add(btnAgregarRedSocial,"cell 3 5");
		
		
	}
	
	public void agregarRedSocial() {
		for(JComponent jc: Componentes) {
			
		}
	}
	
	
	
}
