module com.example.sistemacontroledeposito {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.sistemacontroledeposito to javafx.fxml;
    opens com.example.sistemacontroledeposito.controller to javafx.fxml;

    exports com.example.sistemacontroledeposito;
    exports com.example.sistemacontroledeposito.controller;
    exports com.example.sistemacontroledeposito.model;
}