package bg.tu_varna.sit.oop2project;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

public class HelloController {

    private static final Logger LOGGER = LogManager.getLogger();
    // private final ObservableList<TestObj> testData;
    public Button addButton;

    @FXML
    private TextField nameField;

    // private TestDAO testDAO = new TestDAO();
    @FXML
    private Label welcomeText;

    @FXML
    private TableView<TestObj> testTable;

    @FXML
    private TableColumn<TestObj, String> colName;

    @FXML
    protected void onHelloButtonClick() {
        LOGGER.info("button hello clicked!");
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    // private void loadDevelopersFromDatabase() {
    //     testData.clear();
    //     testData.addAll(testDAO.findAll());
    // }
//
    // public HelloController() {
    //     testData = FXCollections.observableArrayList();
    // }
//
    // @FXML
    // public void initialize() {
    //     DatabaseInitializer.initDatabase();
    //     initTableView();
    //     loadDevelopersFromDatabase();
    // }
//
    // private void initTableView() {
//
    //     colName.setCellValueFactory(new PropertyValueFactory<>("name"));
//
    //     testTable.setItems(testData);
    // }

     @FXML
     protected void handleAddDeveloper() {
         //String name = nameField.getText();
//
         //try {
         //    createTest(name);
         //    clearForm();
         //    showAlert(Alert.AlertType.INFORMATION, "Успешно действие", null, "Успешно добавен!");
         //} catch (IllegalArgumentException exception) {
         //    showAlert(Alert.AlertType.ERROR, "Грешка","Грешка по време на създаване", exception.getMessage());
         //}
     }

    // private boolean createTest(String name) {
    //     try {
    //         TestObj test = new TestObj(name);
    //         TestObj savedDeveloper = testDAO.save(test);
    //         return testData.add(savedDeveloper);
    //     } catch (IllegalArgumentException exception) {
    //         throw exception;
    //     }
    // }

    private void clearForm() {
        nameField.clear();
    }

    private Optional<ButtonType> showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        return alert.showAndWait();
    }

}
