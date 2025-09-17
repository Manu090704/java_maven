package com.prueba;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;

/**
 * Hello world!
 *
 */
public class App extends Application
{
    public void start(Stage stage){
        Label label = new Label("Hola JavaFX con Maven");
        Scene scene = new Scene(label, 500,100);

        stage.setTitle("Primera App con JavaFX y Maven");
        stage.setScene(scene);
        stage.show();
    }
    public static void main( String[] args )
    {
        launch();
    }
}
