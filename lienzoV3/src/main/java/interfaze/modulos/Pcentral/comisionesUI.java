package interfaze.modulos.Pcentral;

import javax.swing.JPanel;
import java.awt.Dimension;
import net.miginfocom.swing.MigLayout;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.BoxLayout;
import java.awt.Component;
import java.awt.Cursor;
import javax.swing.JLabel;
import java.awt.Font;

public class comisionesUI extends JPanel{
	private JTable table;
	private DefaultTableModel tablemodel;
	private JTextField textField;
	
	
	public comisionesUI() {
		setPreferredSize(new Dimension(900, 600));
		setLayout(new MigLayout("", "[18.00][843.00,fill][843.00,fill][]", "[47.00][][29.00][][37.00][488.00]"));
		
		JLabel lblNewLabel = new JLabel("Comisiones");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lblNewLabel, "cell 1 0");
		
		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setHorizontalAlignment(SwingConstants.LEFT);
		add(lblBuscar, "cell 1 1,alignx center");
		
		JPanel barraBusqueda = new JPanel();
		barraBusqueda.setName("");
		barraBusqueda.setToolTipText("");
		add(barraBusqueda, "cell 1 2 2 1");
		barraBusqueda.setLayout(new BoxLayout(barraBusqueda, BoxLayout.X_AXIS));
		
		textField = new JTextField();
		textField.setToolTipText("Ingresa una comision");
		textField.setPreferredSize(new Dimension(50, 20));
		textField.setMinimumSize(new Dimension(40, 20));
		barraBusqueda.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton_5 = new JButton("New button");
		barraBusqueda.add(btnNewButton_5);
		
		JLabel lblcrearComision = new JLabel("Crear Comision");
		add(lblcrearComision, "flowx,cell 1 3");
		
		JButton btnCrear = new JButton("Crear comision");
		add(btnCrear, "flowx,cell 1 4");
		
		JScrollPane scrollPane = new JScrollPane();
		add(scrollPane, "cell 1 5 2 1,grow");
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		JButton btnNewButton_1 = new JButton("Actualizar comision");
		add(btnNewButton_1, "cell 1 4");
		
		JLabel lblActComision = new JLabel("Actualizar comision");
		add(lblActComision, "cell 1 3");
	}
	
	public void CargarTabla() {
		String [] identificadores = {"id","nombre"};
		tablemodel.setColumnIdentifiers(identificadores);
		tablemodel.addRow(identificadores);
		
	}
	
	
	
}
