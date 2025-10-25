package lk.ijse.holiday_hom.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MenuPageController {
    @FXML
    public Button btnlogout;
    @FXML
    public AnchorPane ancMainContainer;

    @FXML
    private void navigateTo(String path) {
        try {
            // Get the resource URL with proper path resolution
            URL resourceUrl = getClass().getResource(path);
            if (resourceUrl == null) {
                throw new IOException("Cannot find resource: " + path);
            }

            Parent root = FXMLLoader.load(resourceUrl);
            ancMainContainer.getChildren().clear();
            ancMainContainer.getChildren().add(root);

            // Set anchors to make the content fill the container
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
        } catch (IOException e) {
            showError("Navigation Error", "Failed to load: " + path + "\n" + e.getMessage());
            e.printStackTrace();
        }
    }

    // All your navigation methods with proper @FXML annotations
    @FXML
    private void btngoVisitoronaction(ActionEvent event) {
        navigateTo("/view/VisitorPage.fxml");
    }

    @FXML
    private void btngoEmployeeonaction(ActionEvent event) {
        navigateTo("/view/EmployeeAddPage.fxml");
    }

    @FXML
    private void btngoServiceonaction(ActionEvent event) {
        navigateTo("/view/RoomServicePage.fxml");
    }

    @FXML
    private void btngoInvoicegonaction(ActionEvent event) {
        navigateTo("/view/InvoicePage.fxml");
    }

    @FXML
    private void btngoPaymentgonaction(ActionEvent event) {
        navigateTo("/view/PaymentPage.fxml");
    }

    @FXML
    private void btngoDiscountgonaction(ActionEvent event) {
        navigateTo("/view/PromotionPage.fxml");
    }

    @FXML
    private void btngoMaintaincegonaction(ActionEvent event) {

        navigateTo("/view/MaintaincePage.fxml");
    }

    @FXML
    private void btngoBookingonaction(ActionEvent event) {

        navigateTo("/view/BookingPage.fxml");
    }

    @FXML
    private void btngoRoomgonaction(ActionEvent event) {

        navigateTo("/view/RoomAllPage.fxml");
    }

    @FXML
    private void handlelogout(ActionEvent event) {
        try {
            URL resourceUrl = getClass().getResource("/view/LoginPage.fxml");
            if (resourceUrl == null) {
                throw new IOException("Cannot find resource: /view/LoginPage.fxml");
            }

            Parent loginView = FXMLLoader.load(resourceUrl);
            Scene scene = new Scene(loginView);
            Stage stage = (Stage) btnlogout.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            showError("Logout Error", "Failed to load login page: " + e.getMessage());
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

    public void setUsername(String text) {
    }
}