package lab0;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {
    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(FXMLLoader.load(App.class.getResource("/primary.fxml")), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String name) throws IOException {
        scene.setRoot(FXMLLoader.load(App.class.getResource("/" + name + ".fxml")));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
