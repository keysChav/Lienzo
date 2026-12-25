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
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.BoxLayout;
import java.awt.Component;
import java.awt.Cursor;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.function.Consumer;
import java.awt.event.ActionEvent;

public class comisionesUI extends JPanel{
	private JTable table;
	private DefaultTableModel tablemodel;
	private JTextField textField;
	public boolean encendido = true;
	private Consumer<String> alCambiarPanel;
	private Runnable alAbrirFormulario;
	
	
	public comisionesUI(Consumer<String> alCambiarPanel, Runnable alAbrirFormulario) {
		this.alCambiarPanel = alCambiarPanel;
		setPreferredSize(new Dimension(900, 600));
		setLayout(new MigLayout("", "[18.00][843.00][843.00,fill][]", "[47.00][][29.00][][37.00,fill][488.00]"));
		
		JLabel lblNewLabel = new JLabel("Comisiones");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lblNewLabel, "cell 1 0");
		
		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setHorizontalAlignment(SwingConstants.LEFT);
		add(lblBuscar, "cell 1 1,alignx center");
		
		JPanel barraBusqueda = new JPanel();
		barraBusqueda.setName("");
		barraBusqueda.setToolTipText("");
		add(barraBusqueda, "flowx,cell 1 2 2 1");
		barraBusqueda.setLayout(new BoxLayout(barraBusqueda, BoxLayout.X_AXIS));
		
		textField = new JTextField();
		textField.setToolTipText("Ingresa una comision");
		textField.setPreferredSize(new Dimension(130, 20));
		textField.setMinimumSize(new Dimension(40, 20));
		barraBusqueda.add(textField);
		textField.setColumns(10);
		
		JButton btnCrear = new JButton("Crear comision");
		btnCrear.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingUtilities.invokeLater(alAbrirFormulario);
			}
		});
		add(btnCrear, "flowx,cell 1 4");
		
		JScrollPane scrollPane = new JScrollPane();
		add(scrollPane, "cell 1 5 2 1,grow");
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		JButton btnBuscar = new JButton("Buscar");
		add(btnBuscar, "cell 1 4,alignx center");
		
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
