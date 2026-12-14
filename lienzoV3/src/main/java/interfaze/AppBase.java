package interfaze;

import javax.swing.JFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JPanel;
import javax.swing.JMenuItem;
import java.awt.Dimension;

public class AppBase extends JFrame{
	public AppBase() {
		setTitle("Liezo");
		setSize(new Dimension(1000, 600));
		setPreferredSize(new Dimension(1000, 600));
		setMinimumSize(new Dimension(400, 300));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("Archivo");
		menuBar.add(mnNewMenu);
		
		JMenuItem nuevoArchivo = new JMenuItem("Nuevo Archivo");
		mnNewMenu.add(nuevoArchivo);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("New menu item");
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenu Editar = new JMenu("Editar");
		menuBar.add(Editar);
		
		JMenu mnNewMenu_2 = new JMenu("New menu");
		menuBar.add(mnNewMenu_2);
		
		JPanel PanelEste = new JPanel();
		getContentPane().add(PanelEste, BorderLayout.WEST);
		
		JPanel panelNorte = new JPanel();
		getContentPane().add(panelNorte, BorderLayout.NORTH);
		
		JPanel panelSur = new JPanel();
		getContentPane().add(panelSur, BorderLayout.SOUTH);
		
		JPanel panelOeste = new JPanel();
		getContentPane().add(panelOeste, BorderLayout.EAST);
		
		JPanel panelCentro = new JPanel();
		getContentPane().add(panelCentro, BorderLayout.CENTER);
		
	}
	
	public static void main(String[] args) {
		AppBase appInicio = new AppBase();
		appInicio.setVisible(true);
	}
	
}
