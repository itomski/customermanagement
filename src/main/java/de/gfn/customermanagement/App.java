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
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("main-view.fxml"));

        ResourceBundle bundle = ResourceBundle.getBundle("de.gfn.customermanagement.msg");
        fxmlLoader.setResources(bundle); // Sprachen an die Oberfläche binden

        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Customer Management");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}