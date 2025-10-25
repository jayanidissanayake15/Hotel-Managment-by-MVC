package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lk.ijse.holiday_hom.Dto.RoomServiceDTO;
import lk.ijse.holiday_hom.Model.RoomServiceModel;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

public class RoomServicePageController {

    @FXML private TextField txtSearchServiceId;
    @FXML private TextField txtServiceId;
    @FXML private ComboBox<String> cmbServiceType;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TextField txtEmployeeId;
    @FXML private TextField txtVisitorId;
    @FXML private TextField txtRoomNumber;

    @FXML private TableView<RoomServiceDTO> tblRoomService;
    @FXML private TableColumn<RoomServiceDTO, String> colServiceId;
    @FXML private TableColumn<RoomServiceDTO, String> colServiceType;
    @FXML private TableColumn<RoomServiceDTO, String> colStatus;
    @FXML private TableColumn<RoomServiceDTO, String> colEmployeeId;
    @FXML private TableColumn<RoomServiceDTO, String> colVisitorId;
    @FXML private TableColumn<RoomServiceDTO, String> colRoomNumber;
    @FXML private TableColumn<RoomServiceDTO, Timestamp> colDate;

    private final RoomServiceModel model = new RoomServiceModel();

    @FXML
    public void initialize() {
        cmbServiceType.setItems(FXCollections.observableArrayList("Cleaning", "Food Delivery", "Maintenance", "Laundry"));
        cmbStatus.setItems(FXCollections.observableArrayList("Pending", "Completed", "In Progress"));

        colServiceId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getServiceId()));
        colServiceType.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getServiceType()));
        colStatus.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getStatus()));
        colEmployeeId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEmployeeId()));
        colVisitorId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getVisitorId()));
        colRoomNumber.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getRoomNumber()));
        colDate.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getServiceDate()));

        loadAllServices();
        generateServiceId();

        tblRoomService.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                fillForm(newSelection);
            }
        });
    }

    private void generateServiceId() {
        String id = "S" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        txtServiceId.setText(id);
    }

    private void loadAllServices() {
        try {
            List<RoomServiceDTO> list = model.getAll();
            ObservableList<RoomServiceDTO> obList = FXCollections.observableArrayList(list);
            tblRoomService.setItems(obList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSave() {
        RoomServiceDTO dto = getDataFromFields();
        try {
            if (model.save(dto)) {
                showAlert("Success", "Service saved successfully.");
                loadAllServices();
                resetFields();
                generateServiceId();
            }
        } catch (SQLException e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    void btnUpdate() {
        RoomServiceDTO dto = getDataFromFields();
        try {
            if (model.update(dto)) {
                showAlert("Updated", "Service updated successfully.");
                loadAllServices();
                resetFields();
                generateServiceId();
            }
        } catch (SQLException e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    void btnDelete() {
        String id = txtServiceId.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this service?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Confirm Delete");
        alert.showAndWait();

        if (alert.getResult() == ButtonType.YES) {
            try {
                if (model.delete(id)) {
                    showAlert("Deleted", "Service deleted.");
                    loadAllServices();
                    resetFields();
                    generateServiceId();
                }
            } catch (SQLException e) {
                showAlert("Error", e.getMessage());
            }
        }
    }

    @FXML
    void btnSearch() {
        String id = txtSearchServiceId.getText();
        try {
            RoomServiceDTO dto = model.search(id);
            if (dto != null) {
                ObservableList<RoomServiceDTO> filteredList = FXCollections.observableArrayList(dto);
                tblRoomService.setItems(filteredList);  // Show only the matching service
                fillForm(dto);
            } else {
                showAlert("Not Found", "No service with that ID.");
                tblRoomService.setItems(FXCollections.observableArrayList()); // Clear table if not found
            }
        } catch (SQLException e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    void btnReset() {
        resetFields();
        generateServiceId();
        loadAllServices(); // Reload the full list
    }

    private RoomServiceDTO getDataFromFields() {
        return new RoomServiceDTO(
                txtServiceId.getText(),
                cmbServiceType.getValue(),
                cmbStatus.getValue(),
                txtEmployeeId.getText(),
                txtVisitorId.getText(),
                txtRoomNumber.getText(),
                null
        );
    }

    private void fillForm(RoomServiceDTO dto) {
        txtServiceId.setText(dto.getServiceId());
        cmbServiceType.setValue(dto.getServiceType());
        cmbStatus.setValue(dto.getStatus());
        txtEmployeeId.setText(dto.getEmployeeId());
        txtVisitorId.setText(dto.getVisitorId());
        txtRoomNumber.setText(dto.getRoomNumber());
    }

    private void resetFields() {
        cmbServiceType.getSelectionModel().clearSelection();
        cmbStatus.getSelectionModel().clearSelection();
        txtEmployeeId.clear();
        txtVisitorId.clear();
        txtRoomNumber.clear();
        txtSearchServiceId.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
