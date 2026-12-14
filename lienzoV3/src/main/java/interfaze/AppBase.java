package interfaze;

import javax.swing.JFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JPanel;

import interfaze.modulos.barraLateral;
import interfaze.modulos.encabezado;
import interfaze.modulos.paginaPrincipal;
import interfaze.modulos.Pcentral.comisiones;

import javax.swing.JMenuItem;
import java.awt.Dimension;
import java.awt.Component;
import net.miginfocom.swing.MigLayout;
import java.awt.FlowLayout;

public class AppBase extends JFrame{
	public AppBase() {
		setSize(new Dimension(1200, 800));
		getContentPane().setPreferredSize(new Dimension(1200, 800));
		setTitle("Liezo");
		setPreferredSize(new Dimension(1200, 600));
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
		
		JMenu mnNewMenu_1 = new JMenu("New menu");
		menuBar.add(mnNewMenu_1);
		
		JMenu mnNewMenu_3 = new JMenu("New menu");
		menuBar.add(mnNewMenu_3);
		
		JMenu mnNewMenu_4 = new JMenu("New menu");
		menuBar.add(mnNewMenu_4);
		
		JPanel PanelEste = new JPanel();
		getContentPane().add(PanelEste, BorderLayout.WEST);
		PanelEste.add(new barraLateral());
		
		JPanel panelNorte = new JPanel();
		getContentPane().add(panelNorte, BorderLayout.NORTH);
		panelNorte.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		panelNorte.add(new encabezado());
		
		JPanel panelSur = new JPanel();
		getContentPane().add(panelSur, BorderLayout.SOUTH);
		
		JPanel panelOeste = new JPanel();
		getContentPane().add(panelOeste, BorderLayout.EAST);
		
		JPanel panelCentro = new JPanel();
		getContentPane().add(panelCentro, BorderLayout.CENTER);
		panelCentro.add(new paginaPrincipal());
	}
	
	
	
	public static void main(String[] args) {
		AppBase appInicio = new AppBase();
		appInicio.setVisible(true);
	}
	
}
