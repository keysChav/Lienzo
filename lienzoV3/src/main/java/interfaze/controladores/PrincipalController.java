package interfaze.controladores;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class PrincipalController {

    @FXML private BorderPane rootPane;
    @FXML private Label lblUsuario;
    @FXML private ScrollPane scrollCentral;
    @FXML private Button btnClientes;
    @FXML private Button btnTrabajos;
    @FXML private Button btnVentas;
    @FXML private Button btnInventario;
    @FXML private Button btnReportes;

    @FXML
    private void initialize() {
        mostrarSeccion("Bienvenido");
    }

    // Menú Archivo / Ayuda
    @FXML private void onCerrar() { Platform.exit(); }

    @FXML
    private void onAcercaDe() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Acerca de");
        alerta.setHeaderText("Gestión de Artista");
        alerta.setContentText("Programa de gestión de clientes y comisiones.");
        alerta.showAndWait();
    }

    // Comisiones
    @FXML private void onPagos()      { mostrarSeccion("Pagos"); }
    @FXML private void onCategorias() { mostrarSeccion("Categorías"); }
    @FXML private void onServicios()  { mostrarSeccion("Servicios"); }

    // Menú lateral
    @FXML private void onClientes()   { mostrarSeccion("Clientes"); }
    @FXML private void onMisTrabajos(){ mostrarSeccion("Mis Trabajos"); }
    @FXML private void onVentas()     { mostrarSeccion("Ventas"); }
    @FXML private void onInventario() { mostrarSeccion("Inventario"); }
    @FXML private void onReportes()   { mostrarSeccion("Reportes"); }

    /** Pone una vista en el área central. */
    private void mostrarSeccion(String titulo) {
        Label etiqueta = new Label(titulo);
        etiqueta.getStyleClass().add("titulo-seccion");
        StackPane panel = new StackPane(etiqueta);
        panel.setAlignment(Pos.CENTER);
        cambiarContenido(panel);
    }

    private void cambiarContenido(Node nodo) {
        scrollCentral.setContent(nodo);
    }
}