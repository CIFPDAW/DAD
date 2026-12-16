package alarmas;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicación.
 *
 * @author Francisco Daniel Darias González
 * @version 1.0
 */
public class AlarmasApp extends Application {

    /** Crea la aplicación. */
    public AlarmasApp() {
    }

    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("Graficos.fxml"));
        stage.setTitle("Informe de alarmas");
        stage.setScene(new Scene(root));
        stage.show();
    }

    /**
     * Arranca la aplicación.
     *
     * @param args argumentos (no se usan)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
