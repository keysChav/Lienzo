package interfaze;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Reemplaza "TuVista.fxml" por el nombre exacto de tu archivo FXML
        URL rutaFxml = Objects.requireNonNull(
            getClass().getResource("/interfaze/vistas/formularioComision.fxml"),
            "No se encontró el archivo FXML en /interfaze/vista/"
        );

        FXMLLoader loader = new FXMLLoader(rutaFxml);
        Parent raiz = loader.load();

        Scene escena = new Scene(raiz, 1200, 700);
        stage.setTitle("Gestión de Artista");
        stage.setMinWidth(900);
        stage.setMinHeight(500);
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}