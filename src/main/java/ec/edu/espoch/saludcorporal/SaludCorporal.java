package ec.edu.espoch.saludcorporal;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class SaludCorporal extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("Calculadora.fxml"));

        Parent root = loader.load();

        Scene scene = new Scene(root, 400, 600);

        scene.getStylesheets().add(
                getClass().getResource(
                        "/styles/calculadora.css").toExternalForm());

        stage.setTitle("SaludCorporal - Calculadora IMC");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}