module de.gfn.customermanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens de.gfn.customermanagement to javafx.fxml;
    exports de.gfn.customermanagement;
}