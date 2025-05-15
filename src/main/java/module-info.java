module lk.ijse.my_last_only_last {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens lk.ijse.my_last_only_last to javafx.fxml;
 opens lk.ijse.my_last_only_last.Controller to javafx.fxml;
 exports lk.ijse.my_last_only_last;
}