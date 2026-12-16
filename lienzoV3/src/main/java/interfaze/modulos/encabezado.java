package interfaze.modulos;

import javax.swing.JPanel;
import java.awt.Dimension;
import javax.swing.JSeparator;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPopupMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BoxLayout;

public class encabezado extends JPanel{
 
	public encabezado() {
		setPreferredSize(new Dimension(1150, 60));
		setLayout(new MigLayout("", "[13.00px][66.00][240.00][][][][][][][][][][][][][][][][][][][][][grow][]", "[58.00px]"));
		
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
		
		JLabel lblNewLabel = new JLabel("Aqui debe de ir la hora");
		add(lblNewLabel, "cell 24 0,alignx trailing");
		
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
}
