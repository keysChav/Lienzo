package interfaze.modulos;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

import interfaze.AppBase;
import net.miginfocom.swing.MigLayout;

public class barraLateral extends JPanel {
	
	private ArrayList<Component> botones;
	private JButton btnClientes;
	private JButton btnMateriales;
	private JButton btnObras;
	private JButton btnProductos;
	private JButton btnComisiones;
	private JButton btnUsuario;
	private JButton btnAjustes;
	private MigLayout migLayout;
	private JPanel opComisiones;
	private JPanel foto;
	JLabel lblNomUsuario;
	private boolean encendido = false;
	private Consumer<String> alCambiarPanel;
	
	public barraLateral(Consumer<String> alCambiarPanel) {
		this.alCambiarPanel = alCambiarPanel;
		this.botones = new ArrayList<Component>();
		
		migLayout = new MigLayout("", "[157.00,grow]", "[30.00px][30.00px][30.00px][30.00px]");
		setLayout(migLayout);
		
		foto = new JPanel();
		foto.setPreferredSize(new Dimension(50, 50));
		foto.setMinimumSize(new Dimension(50, 50));
		add(foto, "cell 0 8,alignx center,aligny top");
		
		lblNomUsuario = new JLabel("Aqui debe de ir un nombre");
		add(lblNomUsuario, "cell 0 8,alignx center");
		
		btnComisiones = new JButton("Clientes");
		btnComisiones.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnComisiones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				alCambiarPanel.accept("CLIENTES");
			    SwingUtilities.invokeLater(reloadPanel());
			}
		});
		
		btnClientes = new JButton("Clientes IDN");
		btnClientes.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				alCambiarPanel.accept("CLIENTES");
				
			}
		});
		
		btnMateriales = new JButton("Materiales");
		btnMateriales.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnMateriales.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		
		btnObras = new JButton("Obras");
		btnObras.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnObras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		
		btnProductos = new JButton("Productos");
		btnProductos.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnProductos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		
		btnUsuario = new JButton("Usuarios");
		btnUsuario.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				alCambiarPanel.accept("USUARIOS");
			}
		});
		
		btnAjustes = new JButton("Ajustes");
		btnAjustes.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnAjustes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		
		
		botones.add(btnClientes);
		botones.add(btnMateriales);
		botones.add(btnObras);
		botones.add(btnProductos);
		botones.add(btnUsuario);
		opcionesDeComisiones();
		crearPanel();
		
	}
	
	public void crearPanel() {
		removeAll();
		
		add(btnComisiones,"cell 0 0,grow");
		if(encendido) {
			//System.out.println(encendido);
			add(opComisiones,"cell 0 1,grow");
			int pos = 2;
			for(Component c : botones) {
				add(c,"cell 0 "+pos+",grow");
				pos++;
			}
			add(new Label(""),"cell 0 7,span,grow,push");
			add(foto, "cell 0 8,alignx center,aligny top");
			add(lblNomUsuario, "cell 0 8,alignx center");
			add(btnAjustes,"cell 0 9,grow");
			opComisiones.setVisible(true);
			encendido = false;	
		}else if(encendido == false) {
			//System.out.println(encendido);
			int pos = 1;
			for(Component c : botones) {
				add(c,"cell 0 "+pos+",grow");
				pos++;
			}
			add(new Label(""),"cell 0 7,span,grow,push");
			add(foto, "cell 0 8,alignx center,aligny top");
			add(lblNomUsuario, "cell 0 8,alignx center");
			add(btnAjustes,"cell 0 9,span,grow");
			opComisiones.setVisible(false);
			encendido = true;
		}
		
		repaint();
		revalidate();
	}
	
	
	public void opcionesDeComisiones() {
		opComisiones = new JPanel();
		opComisiones.setBorder(new LineBorder(new Color(0, 255, 255)));
		MigLayout miglayout = new MigLayout("", "[70.00,grow]", "[30.00px][30.00px][30.00px][30.00px]");
		opComisiones.setLayout(miglayout);
		//JButton btnOpcion1 = new JButton("Hola que hace");
		JButton btnOpcion2 = new JButton("Pagos");
		btnOpcion2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		//opComisiones.add(btnOpcion1,"cell 0 0,grow");
		opComisiones.add(btnOpcion2,"cell 0 0,grow");
		opComisiones.setVisible(true);
			
	}
	
	public Runnable reloadPanel() {
		return () -> crearPanel();
	}
	
	
}