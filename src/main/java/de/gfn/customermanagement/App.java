package de.gfn.customermanagement;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ResourceBundle;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Liest die Struktur der FXML-Datei ein
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("main-view.fxml"));

        // Vorgabe der Sprachdateien
        ResourceBundle bundle = ResourceBundle.getBundle("de.gfn.customermanagement.msg");
        fxmlLoader.setResources(bundle); // Sprachen an die Oberfläche binden

        // Geladene Oberflächen-Struktur wird als Objektbaum an zu einer Scene
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Customer Management");
        stage.setScene(scene); // Scene wird zur Anzeige auf die Bühne gebracht
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}