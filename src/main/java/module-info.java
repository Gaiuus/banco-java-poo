module com.banco.bancojava {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.banco.bancojava to javafx.fxml;
    exports com.banco.bancojava;
}