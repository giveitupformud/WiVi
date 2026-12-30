package wivi.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class WiViApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(WiViApplication.class.getResource("GUI-Konzept.fxml"));
        Scene scene = new Scene(loader.load(), 320, 240);
        stage.setTitle("WiVi");
        stage.setScene(scene);
        stage.show();
    }
}
