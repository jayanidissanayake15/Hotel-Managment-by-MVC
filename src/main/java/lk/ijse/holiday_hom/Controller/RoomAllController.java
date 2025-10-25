package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import lk.ijse.holiday_hom.Dto.RoomAllPageDTO;
import lk.ijse.holiday_hom.Model.RoomAllModel;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;

public class RoomAllController {

    @FXML private TextField txtRoomNumber;
    @FXML private ComboBox<String> cmbRoomType;
    @FXML private ComboBox<String> cmbFacility;
    @FXML private ComboBox<String> cmbMaxOccupancy;
    @FXML private ComboBox<String> cmbRoomStatus;
    @FXML private TextField txtRate;
    @FXML private TextField txtSearch;
    @FXML private TableView<RoomAllPageDTO> tblAllRooms;
    @FXML private TableColumn<RoomAllPageDTO, String> colRoomNumber;
    @FXML private TableColumn<RoomAllPageDTO, String> colRoomType;
    @FXML private TableColumn<RoomAllPageDTO, String> colFacility;
    @FXML private TableColumn<RoomAllPageDTO, Integer> colMaxOccupancy;
    @FXML private TableColumn<RoomAllPageDTO, Double> colRoomRate;
    @FXML private TableColumn<RoomAllPageDTO, String> colRoomStatus;
    @FXML private TableColumn<RoomAllPageDTO, String> colRoomAddDate;

    @FXML
    public AnchorPane Roomanckarpain;

    public void initialize() {
        loadComboBoxData();
        setupTableColumns();
        loadAllRooms();
        setupTableSelectionListener();
        setupTextFormatters();
    }

    private void loadComboBoxData() {
        ObservableList<String> roomTypes = FXCollections.observableArrayList(
                "Single", "Double", "Suite", "Deluxe", "Family"
        );
        cmbRoomType.setItems(roomTypes);

        ObservableList<String> facilities = FXCollections.observableArrayList(
                "AC, TV, WiFi", "AC, TV", "TV, WiFi", "AC only", "Basic"
        );
        cmbFacility.setItems(facilities);

        ObservableList<String> occupancy = FXCollections.observableArrayList(
                "1", "2", "3", "4", "5"
        );
        cmbMaxOccupancy.setItems(occupancy);

        ObservableList<String> status = FXCollections.observableArrayList(
                "Available", "Occupied", "Maintenance", "Reserved"
        );
        cmbRoomStatus.setItems(status);
    }

    private void setupTableColumns() {
        colRoomNumber.setCellValueFactory(cell -> cell.getValue().roomNumberProperty());
        colRoomType.setCellValueFactory(cell -> cell.getValue().roomTypeProperty());
        colFacility.setCellValueFactory(cell -> cell.getValue().facilityProperty());
        colMaxOccupancy.setCellValueFactory(cell -> cell.getValue().maxOccupancyProperty().asObject());
        colRoomRate.setCellValueFactory(cell -> cell.getValue().roomRateProperty().asObject());
        colRoomStatus.setCellValueFactory(cell -> cell.getValue().roomStatusProperty());
        colRoomAddDate.setCellValueFactory(cell -> cell.getValue().roomAddDateProperty());
    }

    private void setupTextFormatters() {
        txtRate.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*\\.?\\d*")) {
                return change;
            }
            return null;
        }));
    }

    private void loadAllRooms() {
        try {
            List<RoomAllPageDTO> roomList = RoomAllModel.getAllRooms();
            tblAllRooms.setItems(FXCollections.observableArrayList(roomList));
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load rooms: " + e.getMessage());
        }
    }

    private void setupTableSelectionListener() {
        tblAllRooms.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtRoomNumber.setText(newSelection.getRoomNumber());
                cmbRoomType.setValue(newSelection.getRoomType());
                cmbFacility.setValue(newSelection.getFacility());
                cmbMaxOccupancy.setValue(String.valueOf(newSelection.getMaxOccupancy()));
                txtRate.setText(String.valueOf(newSelection.getRoomRate()));
                cmbRoomStatus.setValue(newSelection.getRoomStatus());
            }
        });
    }

    @FXML
    private void onSearchClick() {
        String searchText = txtSearch.getText().trim().toLowerCase();
        if (searchText.isEmpty()) {
            loadAllRooms();
            return;
        }

        ObservableList<RoomAllPageDTO> filteredList = FXCollections.observableArrayList();
        for (RoomAllPageDTO room : tblAllRooms.getItems()) {
            if (room.getRoomNumber().toLowerCase().contains(searchText) ||
                    room.getRoomType().toLowerCase().contains(searchText) ||
                    room.getFacility().toLowerCase().contains(searchText) ||
                    String.valueOf(room.getMaxOccupancy()).contains(searchText) ||
                    String.valueOf(room.getRoomRate()).contains(searchText) ||
                    room.getRoomStatus().toLowerCase().contains(searchText)) {
                filteredList.add(room);
            }
        }
        tblAllRooms.setItems(filteredList);
    }

    @FXML
    private void onResetClick() {
        clearFormFields();
        tblAllRooms.getSelectionModel().clearSelection();
        loadAllRooms();
    }

    private void clearFormFields() {
        txtRoomNumber.clear();
        cmbRoomType.getSelectionModel().clearSelection();
        cmbFacility.getSelectionModel().clearSelection();
        cmbMaxOccupancy.getSelectionModel().clearSelection();
        cmbRoomStatus.getSelectionModel().clearSelection();
        txtRate.clear();
        txtSearch.clear();
    }

    @FXML
    private void onSaveClick() {
        try {
            RoomAllPageDTO dto = getRoomFromForm();
            if (validateRoomData(dto)) {
                if (RoomAllModel.saveRoom(dto)) {
                    showAlert(Alert.AlertType.INFORMATION, "Success", "Room saved successfully!");
                    loadAllRooms();
                    clearFormFields();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Error", "Failed to save room!");
                }
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Error saving room: " + e.getMessage());
        }
    }

    @FXML
    private void onUpdateClick() {
        RoomAllPageDTO selected = tblAllRooms.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a room to update!");
            return;
        }

        try {
            RoomAllPageDTO dto = getRoomFromForm();
            if (validateRoomData(dto)) {
                if (RoomAllModel.updateRoom(dto)) {
                    showAlert(Alert.AlertType.INFORMATION, "Success", "Room updated successfully!");
                    loadAllRooms();
                    clearFormFields();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Error", "Failed to update room!");
                }
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Error updating room: " + e.getMessage());
        }
    }

    @FXML
    private void onDeleteClick() {
        RoomAllPageDTO selected = tblAllRooms.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a room to delete!");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete room " + selected.getRoomNumber() + "?",
                ButtonType.YES, ButtonType.NO);

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try {
                    if (RoomAllModel.deleteRoom(selected.getRoomNumber())) {
                        showAlert(Alert.AlertType.INFORMATION, "Success", "Room deleted successfully!");
                        loadAllRooms();
                        clearFormFields();
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Error", "Failed to delete room!");
                    }
                } catch (SQLException e) {
                    showAlert(Alert.AlertType.ERROR, "Error", "Database error: " + e.getMessage());
                }
            }
        });
    }

    private RoomAllPageDTO getRoomFromForm() throws IllegalArgumentException, NumberFormatException {
        String roomNumber = txtRoomNumber.getText();
        String roomType = cmbRoomType.getValue();
        String facility = cmbFacility.getValue();
        String occupancy = cmbMaxOccupancy.getValue();
        String rate = txtRate.getText();
        String status = cmbRoomStatus.getValue();

        if (roomType == null || facility == null || occupancy == null || status == null ||
                roomNumber.isEmpty() || rate.isEmpty()) {
            throw new IllegalArgumentException("All fields must be filled");
        }

        return new RoomAllPageDTO(
                roomNumber,
                roomType,
                facility,
                Integer.parseInt(occupancy),
                Double.parseDouble(rate),
                status,
                null
        );
    }

    private boolean validateRoomData(RoomAllPageDTO dto) {
        if (dto.getRoomNumber() == null || dto.getRoomNumber().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Room number is required!");
            return false;
        }
        if (dto.getRoomType() == null || dto.getRoomType().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Room type is required!");
            return false;
        }
        if (dto.getFacility() == null || dto.getFacility().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Facility is required!");
            return false;
        }
        if (dto.getRoomRate() <= 0) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Room rate must be positive!");
            return false;
        }
        if (dto.getRoomStatus() == null || dto.getRoomStatus().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Room status is required!");
            return false;
        }
        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void btnRoomDetails(ActionEvent event) {
        navigateTo("/view/RoomPage.fxml");
    }



    private void navigateTo(String path) {
        try {
            URL resource = getClass().getResource(path);
            if (resource == null) {
                throw new IOException("FXML file not found: " + path);
            }
            Parent root = FXMLLoader.load(resource);
            Roomanckarpain.getChildren().clear();
            Roomanckarpain.getChildren().add(root);
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Navigation Error", "Failed to load view: " + e.getMessage());
            e.printStackTrace();
        }
    }
}