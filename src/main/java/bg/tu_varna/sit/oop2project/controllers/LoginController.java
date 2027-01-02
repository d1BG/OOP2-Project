package bg.tu_varna.sit.oop2project.controllers;

import bg.tu_varna.sit.oop2project.CourierApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class LoginController {
    public VBox root;
    public TextField usernameField;
    public PasswordField passwordField;

    public void onRegisterClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CourierApplication.class.getResource("fxml/register-view.fxml"));
        root.getScene().setRoot(fxmlLoader.load());
    }

    public void onLoginClick(ActionEvent actionEvent) {
    }

    public void onTrackClick(ActionEvent actionEvent) {
    }
}
