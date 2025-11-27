package ejercicio10;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Leonardo Manuel Tolaba
 */
public class Ejercicio10 extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/vistaPrincipal.fxml"));
        try {
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.setTitle("Ejercicio 10");
            stage.show();
        } catch (IOException ex) {
            System.out.println("Error al cargar vista: " + ex.getMessage());
        }

    }

    public static void main(String[] args) {
        launch(args);
    }

}
