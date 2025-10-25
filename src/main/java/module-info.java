module lk.ijse.holiday_hom {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens lk.ijse.holiday_hom to javafx.fxml;
 opens lk.ijse.holiday_hom.Controller to javafx.fxml;
 exports lk.ijse.holiday_hom;
}