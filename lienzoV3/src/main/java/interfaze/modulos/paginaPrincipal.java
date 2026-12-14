package interfaze.modulos;

import javax.swing.JPanel;

import interfaze.modulos.Pcentral.comisiones;

import java.awt.CardLayout;

public class paginaPrincipal extends JPanel{
	public paginaPrincipal() {
		setLayout(new CardLayout(0, 0));
		
		JPanel panel = new JPanel();
		add(new comisiones());
		
	}
}
