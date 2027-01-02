package bg.tu_varna.sit.oop2project.controllers;

import bg.tu_varna.sit.oop2project.CourierApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class RegisterController {
    public VBox root;
    public TextField firstNameField;
    public TextField lastNameField;
    public TextField phoneField;
    public TextField usernameField;
    public PasswordField passwordField;

    public void onLoginClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CourierApplication.class.getResource("fxml/login-view.fxml"));
        root.getScene().setRoot(fxmlLoader.load());
    }

    public void onRegisterClick(ActionEvent actionEvent) {
    }
}
