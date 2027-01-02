package bg.tu_varna.sit.oop2project.controllers;

import bg.tu_varna.sit.oop2project.CourierApplication;
import bg.tu_varna.sit.oop2project.dao.UserDAO;
import bg.tu_varna.sit.oop2project.models.User;
import bg.tu_varna.sit.oop2project.util.PasswordHasher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.Optional;

public class RegisterController {
    public VBox root;
    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField phoneField;
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    private UserDAO registerDAO = new UserDAO();
    private PasswordHasher passwordHasher = new PasswordHasher();

    public void onLoginClick(ActionEvent actionEvent) throws IOException {
        loadLoginForm();
    }

    private void loadLoginForm() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(CourierApplication.class.getResource("fxml/login-view.fxml"));
        root.getScene().setRoot(fxmlLoader.load());
    }

    public void onRegisterClick(ActionEvent actionEvent) {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String phone = phoneField.getText();
        String username = usernameField.getText();
        String password = passwordHasher.hash(passwordField.getText());

        try { // TODO: needs validations and checks - phone number is ~10 numbers and username uniqueness
            registerDAO.save(new User(firstName, lastName, phone, username, password));
            showAlert(Alert.AlertType.INFORMATION, "User Added", "User Added", "User " + username + " added successfully");
            loadLoginForm();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Register Error", "Error", e.getMessage());
        }
    }

    private Optional<ButtonType> showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        return alert.showAndWait();
    }
}
