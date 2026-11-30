package hellofxmysql;

import java.io.IOException;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/*
 * Mi login (HelloFXMysql) adaptado para funcionar como COMPONENTE, igual que loginapp.Login:
 *
 * 1. Se quita la herencia de Application (y con ella start() y main()),
 *    porque quien arranca JavaFX es el launcher (MiLogin_Launcher).
 * 2. Se expone la ventana del login (login_stage) como atributo estático,
 *    para que el launcher pueda cerrarla.
 * 3. Se añade el indicador isValidated (BooleanProperty): FXMLController lo
 *    pone a true cuando el usuario y la contraseña son correctos, y el
 *    launcher escucha ese cambio para abrir la aplicación principal.
 */
public class HelloFXMysql { // extends Application {

    public static Stage login_stage = new Stage();

    public static BooleanProperty isValidated = new SimpleBooleanProperty(false);

    public HelloFXMysql() {}

    // Antes: public void start(Stage stage) throws IOException
    public void login() throws IOException {
        MySQL.bd = MySQL.cargarDesdeArchivo();

        Parent root = FXMLLoader.load(HelloFXMysql.class.getResource("FXML.fxml"));
        login_stage.setTitle("LOGINFX");
        login_stage.setScene(new Scene(root));
        login_stage.show();
    }

    /*
    public static void main(String[] args) {
        launch(args);
    }
    */
}
