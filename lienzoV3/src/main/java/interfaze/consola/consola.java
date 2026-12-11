package interfaze.consola;

import java.sql.SQLException;
import java.util.Scanner;

import dao.usuario.usuario;
import dao.usuario.usuarioControl;
public class consola {
	
	
	protected void iniciar(Scanner scanner) {
		System.out.println("Ingrese alguno de estos comandos");
		while(true) {
			System.out.println("1.- usuario");
			System.out.println("2.- comisiones");
			System.out.println("3.- exit");
			String comando = scanner.nextLine();
			
			
			switch(comando) {
				case "usuario"	:
					System.out.println("\nbienvenido al menu de ingresar usuarios");
					usuariosConsola(scanner);
					break;
				case "comisiones":
					System.out.println("En proceso");
					break;
				default : break;
			}
			if(comando.equals("exit")) {
				break;
			}
			
		}
	}
	
	public void usuariosConsola(Scanner scanner) {
		while(true) {
			
			usuarioControl control = new usuarioControl();
			
			System.out.println("Ingresa una letra para realizar la accion");
			System.out.println("a.-Crear Usuario");
			System.out.println("b.-Actualizar usuario");
			System.out.println("c.-Borrar Usuario");
			System.out.println("d.-Leer usuario");
			System.out.println("f.-Todos los usuarios");
			String comando = scanner.nextLine();
			
			switch (comando) {
			case "a": 
				System.out.println("Ingresa el nombre de usuario");
				String nombreInsert = scanner.nextLine();
				System.out.println("Ingresa la contraseña");
				String contraInsert = scanner.nextLine();
				try {
					control.crearUsuario(new usuario(nombreInsert, contraInsert));
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;
			
			case "b":
				System.out.println("Ingresa el nombre de usuario");
				String nombreActu = scanner.nextLine();
				System.out.println("Ingresa la contraseña");
				String contraActu = scanner.nextLine();
				try {
					control.actualizarUsuario(new usuario(nombreActu, contraActu));
				}catch (SQLException e) {
					e.printStackTrace();
				}
				
				break;
			case "c":
				
				
				break;
			
			default:
				break;
			}
			if(comando.equals("exit")) {
				break;
			}
		}
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		consola consola = new consola();
		consola.iniciar(scanner);
		
	}

}
