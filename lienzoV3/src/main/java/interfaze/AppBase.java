package interfaze;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Label;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import interfaze.modulos.barraLateral;
import interfaze.modulos.Pcentral.comisionesUI;
import interfaze.modulos.Pcentral.usuariosUI;

public class AppBase extends JFrame{
	private JPanel panelCentro;
	private Label lblHora;
	
	public AppBase() {
		setSize(new Dimension(1200, 800));
		getContentPane().setPreferredSize(new Dimension(1200, 800));
		setTitle("Liezo");
		setPreferredSize(new Dimension(1200, 600));
		setMinimumSize(new Dimension(400, 300));
		setLocationRelativeTo(null);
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
		
		JButton btnNotificaciones = new JButton("Not");
		btnNotificaciones.setMinimumSize(new Dimension(60, 23));
		btnNotificaciones.setMaximumSize(new Dimension(60, 23));
		btnNotificaciones.setPreferredSize(new Dimension(60, 23));
		
		lblHora = new Label();
		lblHora.setAlignment(Label.RIGHT);
		menuBar.add(Box.createHorizontalGlue());
		menuBar.add(btnNotificaciones);
		menuBar.add(lblHora);
		
		//Panel Oeste
		barraLateral barra = new barraLateral(this::mostrarPanel);
		getContentPane().add(barra, BorderLayout.WEST);
		
		//panelNorte
		//encabezado encabezado = new encabezado();
		//getContentPane().add(encabezado, BorderLayout.NORTH);
		
		JPanel panelSur = new JPanel();
		getContentPane().add(panelSur, BorderLayout.SOUTH);
		
		JPanel panelOeste = new JPanel();
		getContentPane().add(panelOeste, BorderLayout.EAST);
		
		panelCentro = new JPanel();
		panelCentro.setLayout(new CardLayout());
		getContentPane().add(panelCentro, BorderLayout.CENTER);
		//Agregar los modulos al panel centarl
		panelCentro.add(new comisionesUI(),"COMISIONES");
		panelCentro.add(new usuariosUI(),"USUARIOS");
		
		iniciarReloj();
	}
	
	
	
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (UnsupportedLookAndFeelException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		AppBase appInicio = new AppBase();
		appInicio.setVisible(true);
	}
	
	private void iniciarReloj() {
	    DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss a");
	    
	    Timer timer = new Timer(1000, e -> {
	    	lblHora.setText(LocalDateTime.now().format(formato));
	    }); 
	    timer.setInitialDelay(0);
	    timer.start();
	    
	}
	
	public void mostrarPanel(String nombre) {
	    CardLayout cl = (CardLayout) panelCentro.getLayout();
	    cl.show(panelCentro, nombre);
	}
	
}
