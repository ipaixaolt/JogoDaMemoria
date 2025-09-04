module com.principal_Isadellis {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.principal_Isadellis to javafx.fxml;
    exports com.principal_Isadellis;
    exports com.controllers;
    opens com.controllers to javafx.fxml;
}