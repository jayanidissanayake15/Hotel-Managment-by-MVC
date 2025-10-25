package lk.ijse.holiday_hom.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;

public class RoomPageController {

    @FXML
    public AnchorPane ancR001;
    @FXML
    public AnchorPane ancR002;
    @FXML
    public AnchorPane ancR003;
    @FXML
    public AnchorPane ancR004;
    @FXML
    public AnchorPane ancR005;
    @FXML
    public AnchorPane mainAnchorPane;

    @FXML
    private void btnR001(ActionEvent event) {
        showRoomDetails("R001");
    }

    @FXML
    private void btnR002(ActionEvent event) {
        showRoomDetails("R002");
    }

    @FXML
    private void btnR003(ActionEvent event) {
        showRoomDetails("R003");
    }

    @FXML
    private void btnR004(ActionEvent event) {
        showRoomDetails("R004");
    }

    @FXML
    private void btnR005(ActionEvent event) {
        showRoomDetails("R005");
    }

    @FXML
    private void btnRoomBack(ActionEvent event) {
        navigateTo("/view/RoomAllPage.fxml");
    }

    @FXML
    private void btnAllRooms(ActionEvent event) {
        navigateTo("/view/RoomAllPage.fxml");
    }

    private void showRoomDetails(String roomNumber) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Room Details");
        alert.setHeaderText("Details for Room " + roomNumber);
        alert.setContentText("Detailed information about room " + roomNumber);
        alert.showAndWait();
    }

    private void navigateTo(String path) {
        try {
            URL resource = getClass().getResource(path);
            if (resource == null) {
                throw new IOException("FXML file not found: " + path);
            }
            Parent root = FXMLLoader.load(resource);
            mainAnchorPane.getChildren().clear();
            mainAnchorPane.getChildren().add(root);
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
        } catch (IOException e) {
            showAlert("Navigation Error", "Failed to load view: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}