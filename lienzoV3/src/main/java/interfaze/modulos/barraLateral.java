package interfaze.modulos;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import net.miginfocom.swing.MigLayout;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

public class barraLateral extends JPanel {
	
	private ArrayList<Component> botones;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnNewButton_3;
	private JButton btnNewButton_4;
	private JButton btnComisiones;
	MigLayout migLayout;
	JPanel koala;
	
	public barraLateral() {
		
		this.botones = new ArrayList<Component>();
		
		migLayout = new MigLayout("", "[157.00,grow]", "[30.00px][30.00px][30.00px][30.00px][30.00px]");
		setLayout(migLayout);
		
		btnComisiones = new JButton("Comisiones");
		btnComisiones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SwingUtilities.invokeLater(runAddOpciones());
				
			}
		});
		add(btnComisiones, "cell 0 0,grow");
		
		btnNewButton_1 = new JButton("New button");
		add(btnNewButton_1, "cell 0 1,grow");
		
		btnNewButton_2 = new JButton("New button");
		add(btnNewButton_2, "cell 0 2,grow");
		
		btnNewButton_3 = new JButton("New button");
		add(btnNewButton_3, "cell 0 3,grow");
		
		btnNewButton_4 = new JButton("New button");
		add(btnNewButton_4, "cell 0 4,grow");
		
		//botones.add(btnComisiones);
		
		botones.add(btnNewButton_1);
		botones.add(btnNewButton_2);
		botones.add(btnNewButton_3);
		botones.add(btnNewButton_4);
		
		
	}
	
	public void addOpcciones(MigLayout migLayout ,ArrayList<Component> botones) {
		
		int i = 0;
		int j = 5;
		
		koala = new JPanel();
		JButton btn = new JButton();
		
		koala.setLayout(new MigLayout("", "[157.00,grow]", "[30.00px][30.00px][30.00px][30.00px][30.00px]"));
		koala.add(btn,"cell 0 0,grow");
		koala.setVisible(true);
		
		add(koala,"cell 0 1,grow");
		
			while(i<botones.size()) {
				add(botones.get(i), "cell 0 "+j+",grow");
				System.out.println("Boton Añadido a la "+"cell 0 "+j+",grow");
				i++;
				j++;
			}
	}
		
	public Runnable runAddOpciones() {
		return () -> addOpcciones(migLayout, botones);
		
	}
	
	
}