package interfaze.modulos.POeste;

import java.awt.Font;
import java.time.LocalDate;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

import interfaze.controladores.auxBotonesClientes;
import net.miginfocom.swing.MigLayout;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class formularioClientes extends JPanel{
	private JTextField JTnombre;
	private JTextField JTdireccion;
	private DatePicker DatePickerfechaNacimiento;
	private DatePickerSettings fechaNacimientoSettings;
	private JTextField JTnombreUsuarioRedSocial;
	private JComboBox<String> CBXRedesSociales;
	private JTextField JTEmailPrincipal;
	private JTextField JTemailAlterno;
	private JTextField JTemailAlternoDos;
	private JComboBox<String> ScrollTipoCliente;
	private DatePicker fechaDeRegistro;
	private JButton btnAgregarRedSocial;
	private JButton btnQuitarRedSocial;
	private JButton JBconfirmar;
	private JButton JBcancelar;
	
	private HashMap<Integer, auxBotonesClientes> componentes;
	private JPanel panelInfo;
	private JScrollPane scrollPane;
	private JPanel panelInfoContacto;
	private JLabel lblRedSocial;
	
	private int PosJcomp = 0;
	
	public formularioClientes() {
		
		componentes = new HashMap<Integer, auxBotonesClientes>();
		JTnombre = new JTextField();
		JBconfirmar = new JButton();
		JBcancelar = new JButton();
		DatePickerSettings configTiempo = new DatePickerSettings(Locale.of("es", "MX"));
		fechaDeRegistro = new DatePicker(configTiempo);
		fechaDeRegistro.setEnabled(false);
		
		btnQuitarRedSocial = new JButton();
		btnQuitarRedSocial.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				SwingUtilities.invokeLater(() -> removerBotones());
				
			}
		});
		
		
		setLayout(new MigLayout("", "[42.00][109.00,grow][173.00][]", "[][][][44.00,grow][28.00]"));
		add(new JLabel("Nuevo cliente"),"cell 1 0");
		DatePickerfechaNacimiento = new DatePicker(fechaNacimientoSettings);
		ScrollTipoCliente = new JComboBox<String>();
		
		panelInfo = new JPanel();
		add(panelInfo, "cell 1 1 2 1,grow");
		panelInfo.setLayout(new MigLayout("", "[15.00][150.00][150.00][]", "[][][][][]"));
		
		//Informacion del cliente
		panelInfo.add(new JLabel("Datos del cliente"),"cell 1 0");
		panelInfo.add(new JLabel("nombre"),"cell 1 1");
		JLabel lblDireccion = new JLabel("Direccion");
		panelInfo.add(lblDireccion,"cell 2 1");
		JTdireccion = new JTextField();
		panelInfo.add(JTdireccion,"cell 2 2,grow");
		JLabel lblFechaNacimiento = new JLabel("Fecha de Nacimiento");
		panelInfo.add(lblFechaNacimiento,"cell 1 3");
		JLabel lblTipoCliente = new JLabel("Tipo de cliente");
		panelInfo.add(lblTipoCliente,"cell 2 3");
		
		panelInfo.add(ScrollTipoCliente,"cell 2 4,grow");
		panelInfo.add(DatePickerfechaNacimiento,"cell 1 4,grow");
		panelInfo.add(JTnombre,"cell 1 2,grow");
		
		//Informacion de contacto
		JLabel lblInformacionDeContacto = new JLabel("Informacion de contacto");
		add(lblInformacionDeContacto,"cell 1 2");
		
		scrollPane = new JScrollPane();
		add(scrollPane, "cell 1 3 2 1,grow");
		
		panelInfoContacto = new JPanel();
		scrollPane.setViewportView(panelInfoContacto);
		panelInfoContacto.setLayout(new MigLayout("", "[20.00][100.00][100.00][100.00]", "[][][][][]"));
		JLabel lblEmailPrincipal = new JLabel("Email principal");
		panelInfoContacto.add(lblEmailPrincipal,"cell 1 1");
		JLabel lblEmailSecundario = new JLabel("Email secundario");
		panelInfoContacto.add(lblEmailSecundario,"cell 2 1");
		JLabel lblEmailTerciario = new JLabel("Email terciario");
		panelInfoContacto.add(lblEmailTerciario,"cell 3 1");
		
		JTEmailPrincipal = new JTextField();
		panelInfoContacto.add(JTEmailPrincipal,"cell 1 2,grow");
		JTemailAlterno = new JTextField();
		panelInfoContacto.add(JTemailAlterno,"cell 2 2,grow");
		JTemailAlternoDos = new JTextField();
		panelInfoContacto.add(JTemailAlternoDos,"cell 3 2,grow");
		
		JLabel lblNombreUsuarioRed = new JLabel("Nombre de usuario");
		panelInfoContacto.add(lblNombreUsuarioRed,"cell 1 3");
		
		lblRedSocial = new JLabel("Red social");
		panelInfoContacto.add(lblRedSocial, "cell 2 3");
		
		JTnombreUsuarioRedSocial = new JTextField();
		panelInfoContacto.add(JTnombreUsuarioRedSocial,"flowx,cell 1 4,grow");
		CBXRedesSociales = new JComboBox<String>();
		panelInfoContacto.add(CBXRedesSociales,"flowx,cell 2 4,grow");
		
		btnAgregarRedSocial = new JButton();
		btnAgregarRedSocial.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				componentes.put(PosJcomp, new auxBotonesClientes(PosJcomp));
				PosJcomp++;
				SwingUtilities.invokeLater(aumnetarBotones());
				
			}
		});
		
		btnAgregarRedSocial.setText("+");
		btnAgregarRedSocial.setPreferredSize(new Dimension(33, 20));
		btnAgregarRedSocial.setMinimumSize(new Dimension(33, 20));
		btnAgregarRedSocial.setMaximumSize(new Dimension(33, 20));
		btnAgregarRedSocial.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panelInfoContacto.add(btnAgregarRedSocial,"cell 3 4");
		
		
	}
	
	public void agregarRedSocial() {
		int celda = 5 ;
		int columna = 1;
		
		
		for(int i = 0; i<componentes.size(); i++) {
			if(componentes.isEmpty()) {
				break;
			}
			for(int j = 0; j<3; j++) {
				try {
					panelInfoContacto.add(componentes.get(i).getComponentes().get(j),"cell "+columna+" "+celda+",grow");
					
					
					if(columna == 3) {
						columna = 0;
						celda++;
						
					}
					columna++;
					
				}catch(Exception e) {
					System.err.println("Error: "+e.getMessage());
				}
			}
		}
		
		
		panelInfoContacto.revalidate();
		panelInfoContacto.repaint();
		System.out.println(componentes.toString());
	}
	
	public void removerBotones() {
		int contador=3;
		for(int i = 0; i<componentes.size(); i++) {
			
			if(componentes.isEmpty()) {
				break;
			}
		}
		panelInfoContacto.revalidate();
		panelInfoContacto.repaint();
	}
	
	private Runnable aumnetarBotones() {
		return () -> agregarRedSocial();
	}
	
	
}