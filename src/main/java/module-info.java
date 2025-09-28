module org.example.logistica {
    requires javafx.controls;
    requires javafx.fxml;


    opens Controller to javafx.fxml;
    exports org.example.logistica;
}