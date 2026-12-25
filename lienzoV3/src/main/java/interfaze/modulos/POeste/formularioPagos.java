package interfaze.modulos.POeste;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.github.lgooddatepicker.components.DatePicker;

import net.miginfocom.swing.MigLayout;

public class formularioPagos extends JFrame{
	private JTextField monto_centavos  = new JTextField();
	private DatePicker fecha_de_abono = new DatePicker();
	private JComboBox<String> tipo_de_abono = new JComboBox<String>();
	private JTextArea nota = new JTextArea();
	
	
	public formularioPagos() {
		getContentPane().setLayout(new MigLayout("", "[168]", "[][][][30.00px][30.00px]") );
		setSize(500, 500);
		
		getContentPane().add(monto_centavos,"cell 0 0,grow");
		getContentPane().add(fecha_de_abono,"cell 0 1");
		getContentPane().add(tipo_de_abono,"cell 0 2");
		
		getContentPane().add(nota,"cell 0 3 1 2,grow");
		nota.setLineWrap(true);
		nota.setWrapStyleWord(true);
		
	}
	
	public static void main(String[] args) {
		formularioPagos formularioPagos = new formularioPagos();
		formularioPagos.setVisible(true);
	}
}
