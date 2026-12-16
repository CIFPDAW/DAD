package alarmas;

import java.io.File;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Controlador de la ventana de gráficos.
 *
 * @author Francisco Daniel Darias González
 * @version 1.0
 */
public class GraficosController {

    @FXML private ImageView imgRegiones;
    @FXML private ImageView imgGenero;
    @FXML private ImageView imgPropietario;
    @FXML private ImageView imgEstadoCivil;
    @FXML private Button btnActualizar;
    @FXML private Label lblEstado;

    /** Crea el controlador. */
    public GraficosController() {
    }

    /** Genera los gráficos al abrir la ventana. */
    @FXML
    private void initialize() {
        actualizar();
    }

    /** Ejecuta el script de R en segundo plano para no bloquear la ventana. */
    @FXML
    private void actualizar() {
        btnActualizar.setDisable(true);
        lblEstado.setText("Generando gráficos...");

        My_Plotter plotter = new My_Plotter("r/graficos.R");
        Task<Boolean> tarea = new Task<>() {
            @Override
            protected Boolean call() throws Exception {
                return plotter.plot();
            }
        };
        tarea.setOnSucceeded(e -> {
            btnActualizar.setDisable(false);
            if (tarea.getValue()) {
                cargarImagenes();
                lblEstado.setText("Gráficos actualizados");
            } else {
                mostrarError(plotter.getSalida());
            }
        });
        tarea.setOnFailed(e -> {
            btnActualizar.setDisable(false);
            mostrarError("No se ha podido ejecutar R: " + tarea.getException().getMessage());
        });

        Thread hilo = new Thread(tarea);
        hilo.setDaemon(true);
        hilo.start();
    }

    private void cargarImagenes() {
        imgRegiones.setImage(leer("regiones.png"));
        imgGenero.setImage(leer("genero.png"));
        imgPropietario.setImage(leer("propietario.png"));
        imgEstadoCivil.setImage(leer("estado_civil.png"));
    }

    private Image leer(String nombre) {
        return new Image(new File("graficos", nombre).toURI().toString());
    }

    private void mostrarError(String mensaje) {
        lblEstado.setText("No se han podido generar los gráficos");
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensaje);
        alerta.setHeaderText("Error al generar los gráficos");
        alerta.show();
    }
}
