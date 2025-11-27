module com.example.periodic_table {
    requires javafx.controls;
    requires javafx.fxml;
    requires junit;


    opens com.example.periodic_table to javafx.fxml;
    exports com.example.periodic_table;
}