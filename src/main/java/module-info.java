module com.ov.mediconnecthopsitalapplication {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    requires javafx.base;
    requires mysql.connector.j;


    opens com.ov.mediconnecthopsitalapplication.controllers to javafx.fxml;


    opens com.ov.mediconnecthopsitalapplication to javafx.fxml;
    exports com.ov.mediconnecthopsitalapplication;
}