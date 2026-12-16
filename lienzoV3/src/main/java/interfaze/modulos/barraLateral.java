package interfaze.modulos;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

import net.miginfocom.swing.MigLayout;

public class barraLateral extends JPanel {
	
	private ArrayList<Component> botones;
	private JButton btnClientes;
	private JButton btnMateriales;
	private JButton btnObras;
	private JButton btnProductos;
	private JButton btnComisiones;
	private MigLayout migLayout;
	private JPanel opComisiones;
	private boolean encendido = false;
	
	public barraLateral() {
		
		this.botones = new ArrayList<Component>();
		
		migLayout = new MigLayout("", "[157.00,grow]", "[30.00px][30.00px][30.00px][30.00px]");
		setLayout(migLayout);
		
		btnComisiones = new JButton("Comisiones");
		btnComisiones.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnComisiones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingUtilities.invokeLater(reloadPanel());
			}
		});
		
		btnClientes = new JButton("Clientes");
		btnClientes.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		btnMateriales = new JButton("Materiales");
		btnMateriales.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		btnObras = new JButton("Obras");
		btnObras.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		btnProductos = new JButton("Productos");
		btnProductos.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		botones.add(btnClientes);
		botones.add(btnMateriales);
		botones.add(btnObras);
		botones.add(btnProductos);
		opcionesDeComisiones();
		crearPanel();
		
	}
	
	public void crearPanel() {
		removeAll();
		revalidate();
		add(btnComisiones,"cell 0 0,grow");
		if(encendido) {
			//System.out.println(encendido);
			add(opComisiones,"cell 0 1,grow");
			int pos = 2;
			for(Component c : botones) {
				add(c,"cell 0 "+pos+",grow");
				pos++;
			}
			opComisiones.setVisible(true);
			encendido = false;	
		}else if(encendido == false) {
			//System.out.println(encendido);
			int pos = 1;
			for(Component c : botones) {
				repaint();
				add(c,"cell 0 "+pos+",grow");
				pos++;
			}
			opComisiones.setVisible(false);
			encendido = true;
		}
		repaint();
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