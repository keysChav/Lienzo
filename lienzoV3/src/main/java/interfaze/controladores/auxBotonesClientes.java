package interfaze.controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JTextField;

public class auxBotonesClientes {
	
	private JTextField JTlineaDeTexto;
	private JComboBox<String> JCRedesSociales;
	private JButton JBRemover;
	private ArrayList<JComponent> elementos = new ArrayList<JComponent>();
	private int key = 0;
	
	public auxBotonesClientes(int key) {
		this.JTlineaDeTexto = new JTextField();
		this.JCRedesSociales = new JComboBox<String>();
		this.JBRemover = new JButton();
		this.JBRemover.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				getKey();
			}
		});
		this.key = key;
		
		
		elementos.add(this.JTlineaDeTexto);
		elementos.add(this.JCRedesSociales);
		elementos.add(this.JBRemover);
	}
	
	public ArrayList<JComponent> getComponentes(){
		return this.elementos;
	}
	
	public int getKey() {
		return this.key;
	}
	
	public String toString() {
		return "Conjunto numero "+key;
	}
	
}
