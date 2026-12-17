package interfaze.modulos;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.Timer;

import net.miginfocom.swing.MigLayout;

public class encabezado extends JPanel{
	
	private JLabel lblHora;
	private JLabel lblReloj;
 
	public encabezado() {
		setPreferredSize(new Dimension(1150, 60));
		setLayout(new MigLayout("", "[13.00px][66.00][240.00][][grow][]", "[58.00px]"));
		
		JPanel foto = new JPanel();
		foto.setPreferredSize(new Dimension(50, 50));
		foto.setMinimumSize(new Dimension(50, 50));
		add(foto, "cell 1 0,alignx center,aligny top");
		
		JLabel lblNomUsuario = new JLabel("Aqui debe de ir un nombre");
		add(lblNomUsuario, "cell 2 0,alignx center");
		
		JButton notificaciones = new JButton("Not");
		notificaciones.setMinimumSize(new Dimension(60, 23));
		notificaciones.setMaximumSize(new Dimension(60, 23));
		notificaciones.setPreferredSize(new Dimension(60, 23));
		add(notificaciones, "cell 23 0,alignx trailing,growy");
		
		JPopupMenu popupMenu = new JPopupMenu();
		popupMenu.setMaximumSize(new Dimension(30, 23));
		popupMenu.setMinimumSize(new Dimension(30, 23));
		addPopup(notificaciones, popupMenu);
		
		lblHora = new JLabel("Aqui debe de ir la hora");
		
		iniciarReloj();
	}
	private static void addPopup(Component component, final JPopupMenu popup) {
		component.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			private void showMenu(MouseEvent e) {
				popup.show(e.getComponent(), e.getX(), e.getY());
			}
		});
	}

	

	private void iniciarReloj() {
	    
	    DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss a");
	    
	    Timer timer = new Timer(1000, e -> {
	    	lblHora.setText(LocalDateTime.now().format(formato));
	    }); 
	    timer.setInitialDelay(0);
	    timer.start();
	    
	    add(lblHora, "cell 24 0,alignx trailing");
	}
}
