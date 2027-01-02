package bg.tu_varna.sit.oop2project;

import bg.tu_varna.sit.oop2project.db.DatabaseInitializer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CourierApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DatabaseInitializer.initDatabase();

        FXMLLoader fxmlLoader = new FXMLLoader(CourierApplication.class.getResource("fxml/login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Куриерски Фирми");
        stage.setScene(scene);
        stage.show();
    }
}
