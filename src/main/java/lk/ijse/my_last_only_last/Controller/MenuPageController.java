package lk.ijse.my_last_only_last.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import javax.imageio.IIOException;
import java.io.IOException;

public class MenuPageController {
    public Button btnlogout;
    public AnchorPane ancMainContainer;

    @FXML
    public void initialize() {
        navigateTo("/view/VisitorPage.fxml");
    }

    public void setUsername(String text) {

    }

    private void navigateTo(String Path)  {
        try {
            AnchorPane view = FXMLLoader.load(getClass().getResource(Path));
            ancMainContainer.getChildren().clear();
            ancMainContainer.getChildren().add(view);

            view.prefWidthProperty().bind(ancMainContainer.widthProperty());
            view.prefHeightProperty().bind(ancMainContainer.heightProperty());
        } catch (IOException e){
            showError("Page Not Found" , e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void btngoVisitoronaction(ActionEvent event) { navigateTo("/view/VisitorPage.fxml");
    }
    @FXML
    public void btngoEmployeeonaction(ActionEvent event) {
    }
    @FXML
    public void btngoServiceonaction(ActionEvent event) {
    }

    public void btngoInvoicegonaction(ActionEvent event) {
    }

    public void btngoPaymentgonaction(ActionEvent event) {
    }

    public void btngoFacilitygonaction(ActionEvent event) {
    }

    public void btngoDiscountgonaction(ActionEvent event) {
    }

    public void btngoMaintaincegonaction(ActionEvent event) {
    }

    public void btngoBookingonaction(ActionEvent event) {
    }

    public void btngoRoomgonaction(ActionEvent event) {
    }

    @FXML
    public void handlelogout(ActionEvent event) {
        try {
            Parent loginView = FXMLLoader.load(getClass().getResource("/view/LoginPage.FXML"));
            Scene scene = new Scene(loginView);

            Stage stage = (Stage) ancMainContainer.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            showError("Page Not Found" , e.getMessage());
            e.printStackTrace();
        }
    }

    private void showError(String header, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
