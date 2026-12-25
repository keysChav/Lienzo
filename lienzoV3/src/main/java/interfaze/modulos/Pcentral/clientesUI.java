package interfaze.modulos.Pcentral;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import net.miginfocom.swing.MigLayout;
import javax.swing.JTextField;

public class clientesUI extends JPanel{
	private DefaultTableModel tablemodel;
	public boolean encendido = true;
	private Consumer<String> alCambiarPanel;
	private Runnable alAbrirFormulario;
	private JTable table;
	private JTextField textField;
	
	
	public clientesUI(Consumer<String> alCambiarPanel, Runnable alAbrirFormulario) {
		
		this.alCambiarPanel = alCambiarPanel;
		setPreferredSize(new Dimension(900, 600));
		setLayout(new MigLayout("", "[18.00][843.00,fill][843.00][]", "[47.00][][][46.00][488.00,grow]"));
		
		JLabel lblTitulo = new JLabel("Clientes");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lblTitulo, "cell 1 0");
		
		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setHorizontalAlignment(SwingConstants.LEFT);
		add(lblBuscar, "cell 1 1,alignx center");
		
		textField = new JTextField();
		add(textField, "flowx,cell 1 2,growx");
		textField.setColumns(10);
		
		JButton btnCrearCliente = new JButton("Crear cliente");
		btnCrearCliente.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				SwingUtilities.invokeLater(alAbrirFormulario);
				
			}
		});
		add(btnCrearCliente, "flowx,cell 1 3");
		
		JButton btnCrear = new JButton("Crear comision");
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		add(btnCrear, "cell 1 3");
		
		JButton btnCards = new JButton("Cards");
		add(btnCards, "flowx,cell 2 3,alignx right");
		
		JButton btnTable = new JButton("Table");
		add(btnTable, "cell 2 3,alignx trailing");
		
		JPanel panelSelector = new JPanel();
		add(panelSelector, "cell 1 4 2 1,grow");
		panelSelector.setLayout(new CardLayout(0, 0));
		
		JScrollPane scrollPaneTable = new JScrollPane();
		panelSelector.add(scrollPaneTable, "name_57996671165600");
		
		table = new JTable();
		scrollPaneTable.setViewportView(table);
		
		JScrollPane scrollPaneCards = new JScrollPane();
		panelSelector.add(scrollPaneCards, "name_58252277830700");
		
		JPanel panelCardsContain = new JPanel();
		scrollPaneCards.setViewportView(panelCardsContain);
		panelCardsContain.setLayout(new MigLayout("", "[]", "[]"));
		
		JButton btnBuscar = new JButton("Buscar");
		add(btnBuscar, "cell 2 2");
		
		
	}
	
	public void CargarTabla() {
		String [] identificadores = {"id","nombre"};
		tablemodel.setColumnIdentifiers(identificadores);
		tablemodel.addRow(identificadores);
		
	}
	
	public void abrirCrearComision() {
		alAbrirFormulario.run();
	}

	
	
}
