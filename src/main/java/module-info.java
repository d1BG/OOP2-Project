module bg.tu_varna.sit.oop2project {
    requires javafx.controls;
    requires javafx.fxml;


    opens bg.tu_varna.sit.oop2project to javafx.fxml;
    exports bg.tu_varna.sit.oop2project;
}