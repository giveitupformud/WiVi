package wivi.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class WiViApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(WiViApplication.class.getResource("GUI-Konzept.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 300, 275);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
