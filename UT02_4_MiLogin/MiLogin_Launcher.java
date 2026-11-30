/*
LAUNCHER QUE ENLAZA MI PROPIO LOGIN (paquete hellofxmysql, en milogin.jar)
CON LA APLICACIÓN DE EJEMPLO helloapp (hello.jar), siguiendo el mismo
esquema que HelloApp_Launcher.

COMPILACIÓN:
javac --module-path path_to_javafx_sdk_folder --add-modules javafx.controls,javafx.graphics,javafx.fxml -cp milogin.jar:hello.jar MiLogin_Launcher.java

EJECUCIÓN (como .jar):
java --module-path path_to_javafx_sdk_folder --add-modules javafx.controls,javafx.graphics,javafx.fxml --enable-native-access=javafx.graphics -jar milogin_launcher.jar
*/

import hellofxmysql.*; // mi login
import helloapp.*;     // aplicación que se abre tras el login
import javafx.application.Application;
import javafx.stage.Stage;

public class MiLogin_Launcher extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        HelloFXMysql logger = new HelloFXMysql();
        try { logger.login(); } catch (Exception e) { e.printStackTrace(System.out); }

        HelloFXMysql.isValidated.addListener((obs, oldValue, newValue) -> {
            if (newValue) {
                HelloFXMysql.login_stage.close();

                HelloApp my_app = new HelloApp();
                try { my_app.hello_app(); } catch (Exception e) { e.printStackTrace(System.out); }
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
