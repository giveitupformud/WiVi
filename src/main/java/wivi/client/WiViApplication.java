package wivi.client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class WiViApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("GUI-Konzept.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 300, 275);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
