package interfaze.modulos;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import interfaze.modulos.Pcentral.comisionesUI;
import interfaze.modulos.Pcentral.usuariosUI;
import net.miginfocom.swing.MigLayout;

import java.awt.CardLayout;
import java.awt.Dimension;

public class paginaPrincipal extends JPanel{
	private JTable table;
	private JTextField textField;
	private usuariosUI users = new usuariosUI();
	
	public paginaPrincipal() {
		setPreferredSize(new Dimension(900, 600));
		setLayout(new MigLayout("", "[18.00][843.00,grow,fill][]", "[29.00][37.00][488.00]"));
		
		JPanel barraBusqueda = new JPanel();
		barraBusqueda.setName("");
		barraBusqueda.setToolTipText("");
		add(barraBusqueda, "cell 1 0");
		barraBusqueda.setLayout(new BoxLayout(barraBusqueda, BoxLayout.X_AXIS));
		
		textField = new JTextField();
		textField.setToolTipText("Ingresa una comision");
		textField.setPreferredSize(new Dimension(50, 20));
		textField.setMinimumSize(new Dimension(40, 20));
		barraBusqueda.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton_5 = new JButton("New button");
		barraBusqueda.add(btnNewButton_5);
		
		JPanel panel = new JPanel();
		add(panel, "cell 1 1,alignx center,aligny center");
		
		JButton btnNewButton = new JButton("New button");
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("New button");
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("New button");
		panel.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("New button");
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("New button");
		panel.add(btnNewButton_4);
		
		JScrollPane scrollPane = new JScrollPane();
		add(scrollPane, "cell 1 2,grow");
		
		table = new JTable();
		scrollPane.setViewportView(table);
		 
	}
	
	
	
}
