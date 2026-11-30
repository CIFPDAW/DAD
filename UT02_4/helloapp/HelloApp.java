package helloapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/* SEE HOW MAIN CLASS HelloApp.java HAS BEEN ADAPTED BY MEANS OF:

First: remove inheritance by commenting "extends Application" along with related code lines
Second: remove main method

 */ 

public class HelloApp { //extends Application {

public static Stage hello_stage = new Stage();

//@Override
//public void start(Stage stage) throws Exception {  

public void hello_app() throws Exception {

        Parent root = FXMLLoader.load(getClass().getResource("hello.fxml"));
        
        Scene scene = new Scene(root);
        
        hello_stage.setTitle("JavaFX");
        hello_stage.setScene(scene);
        hello_stage.show();
    }

/*

public static void main(String[] args) {

launch();

}
 */
     }
