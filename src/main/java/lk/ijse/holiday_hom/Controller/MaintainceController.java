package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.holiday_hom.Dto.MaintainceDto;
import lk.ijse.holiday_hom.Model.MaintainceModel;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class MaintainceController {
    @FXML private ComboBox<String> cmbStatus;
    @FXML private ComboBox<String> cmbType;
    @FXML private DatePicker lastDatePicker;
    @FXML private TextField txtEmployeeName;
    @FXML private ComboBox<String> cmbRoomNumber;
    @FXML private ComboBox<String> cmbAction;
    @FXML private TextField txtSearch;
    @FXML private TableView<MaintainceDto> tblMaintenance;
    @FXML private TableColumn<?, ?> colMaintainId;
    @FXML private TableColumn<?, ?> colMaintainType;
    @FXML private TableColumn<?, ?> colMaintainStatus;
    @FXML private TableColumn<?, ?> colLastMaintainedDay;
    @FXML private TableColumn<?, ?> colEmplyeeName;
    @FXML private TableColumn<?, ?> colRoomNumber;
    @FXML private TableColumn<?, ?> colMaintainAction;
    @FXML private TableColumn<?, ?> colDate;
    @FXML private Label lblStatus;
    @FXML private Label lblTotalRecords;

    private MaintainceModel maintainceModel = new MaintainceModel();

    public void initialize() {
        setCellValueFactory();
        loadAllMaintenance();
        loadComboBoxes();
        setStatus("System Ready", "green");
    }

    private void setCellValueFactory() {
        colMaintainId.setCellValueFactory(new PropertyValueFactory<>("maintenanceId"));
        colMaintainType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colMaintainStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colLastMaintainedDay.setCellValueFactory(new PropertyValueFactory<>("lastMaintainedDate"));
        colEmplyeeName.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colRoomNumber.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        colMaintainAction.setCellValueFactory(new PropertyValueFactory<>("action"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
    }

    private void loadAllMaintenance() {
        tblMaintenance.getItems().clear();
        try {
            List<MaintainceDto> maintenanceList = maintainceModel.getAllMaintenance();
            ObservableList<MaintainceDto> obList = FXCollections.observableArrayList(maintenanceList);
            tblMaintenance.setItems(obList);
            lblTotalRecords.setText(String.valueOf(obList.size()));
        } catch (SQLException e) {
            showErrorAlert("Failed to load maintenance records: " + e.getMessage());
        }
    }

    private void loadComboBoxes() {
        ObservableList<String> statusOptions = FXCollections.observableArrayList(
                "Pending", "In Progress", "Completed", "Cancelled");
        cmbStatus.setItems(statusOptions);

        ObservableList<String> typeOptions = FXCollections.observableArrayList(
                "Electrical", "Plumbing", "HVAC", "Structural", "Cleaning", "Other");
        cmbType.setItems(typeOptions);

        ObservableList<String> actionOptions = FXCollections.observableArrayList(
                "Repair", "Replace", "Clean", "Inspect", "Maintain", "Other");
        cmbAction.setItems(actionOptions);

        ObservableList<String> roomOptions = FXCollections.observableArrayList(
                "101", "102", "103", "201", "202", "203", "301", "302", "303");
        cmbRoomNumber.setItems(roomOptions);
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearFields();
        setStatus("Fields Cleared", "blue");
    }

    private void clearFields() {
        cmbStatus.getSelectionModel().clearSelection();
        cmbType.getSelectionModel().clearSelection();
        lastDatePicker.setValue(null);
        txtEmployeeName.clear();
        cmbRoomNumber.getSelectionModel().clearSelection();
        cmbAction.getSelectionModel().clearSelection();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        MaintainceDto selectedItem = tblMaintenance.getSelectionModel().getSelectedItem();

        if (selectedItem == null) {
            showErrorAlert("Please select a record to delete");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirm Deletion");
        confirmation.setHeaderText("Delete Maintenance Record");
        confirmation.setContentText("Are you sure you want to delete this record?");
        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                boolean isDeleted = maintainceModel.deleteMaintenance(selectedItem.getMaintenanceId());
                if (isDeleted) {
                    showSuccessAlert("Maintenance record deleted successfully");
                    loadAllMaintenance();
                    clearFields();
                    setStatus("Record Deleted", "green");
                } else {
                    showErrorAlert("Failed to delete maintenance record");
                }
            } catch (SQLException e) {
                showErrorAlert("Database error: " + e.getMessage());
            }
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        if (!validateFields()) {
            return;
        }

        try {
            MaintainceDto dto = getMaintenanceDtoFromFields();
            boolean isSaved = maintainceModel.saveMaintenance(dto);

            if (isSaved) {
                showSuccessAlert("Maintenance record saved successfully");
                loadAllMaintenance();
                clearFields();
                setStatus("Record Saved", "green");
            } else {
                showErrorAlert("Failed to save maintenance record");
            }
        } catch (SQLException e) {
            showErrorAlert("Database error: " + e.getMessage());
        }
    }

    private MaintainceDto getMaintenanceDtoFromFields() {
        return new MaintainceDto(
                0,
                cmbType.getValue(),
                cmbStatus.getValue(),
                Date.valueOf(lastDatePicker.getValue()),
                txtEmployeeName.getText(),
                cmbRoomNumber.getValue(),
                cmbAction.getValue(),
                null
        );
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        MaintainceDto selectedItem = tblMaintenance.getSelectionModel().getSelectedItem();

        if (selectedItem == null) {
            showErrorAlert("Please select a record to update");
            return;
        }

        if (!validateFields()) {
            return;
        }

        try {
            MaintainceDto dto = getMaintenanceDtoFromFields();
            dto.setMaintenanceId(selectedItem.getMaintenanceId());

            boolean isUpdated = maintainceModel.updateMaintenance(dto);

            if (isUpdated) {
                showSuccessAlert("Maintenance record updated successfully");
                loadAllMaintenance();
                clearFields();
                setStatus("Record Updated", "green");
            } else {
                showErrorAlert("Failed to update maintenance record");
            }
        } catch (SQLException e) {
            showErrorAlert("Database error: " + e.getMessage());
        }
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
        String keyword = txtSearch.getText().trim();

        if (keyword.isEmpty()) {
            loadAllMaintenance();
            return;
        }

        try {
            List<MaintainceDto> searchResults;

            try {
                int id = Integer.parseInt(keyword);
                MaintainceDto dto = maintainceModel.searchMaintenance(id);
                searchResults = dto != null ? List.of(dto) : List.of();
            } catch (NumberFormatException e) {
                searchResults = maintainceModel.searchMaintenance(keyword);
            }

            ObservableList<MaintainceDto> obList = FXCollections.observableArrayList(searchResults);
            tblMaintenance.setItems(obList);
            lblTotalRecords.setText(String.valueOf(obList.size()));
            setStatus("Search Completed: " + obList.size() + " results found", "blue");
        } catch (SQLException e) {
            showErrorAlert("Search error: " + e.getMessage());
        }
    }

    @FXML
    void tblMaintenanceOnMouseClicked(javafx.scene.input.MouseEvent event) {
        if (event.getClickCount() == 1) {
            MaintainceDto selectedItem = tblMaintenance.getSelectionModel().getSelectedItem();

            if (selectedItem != null) {
                cmbStatus.setValue(selectedItem.getStatus());
                cmbType.setValue(selectedItem.getType());
                lastDatePicker.setValue(selectedItem.getLastMaintainedDate().toLocalDate());
                txtEmployeeName.setText(selectedItem.getEmployeeName());
                cmbRoomNumber.setValue(selectedItem.getRoomNumber());
                cmbAction.setValue(selectedItem.getAction());

                setStatus("Record Loaded for Editing", "blue");
            }
        }
    }

    private boolean validateFields() {
        if (cmbStatus.getValue() == null) {
            showErrorAlert("Please select status");
            return false;
        }
        if (cmbType.getValue() == null) {
            showErrorAlert("Please select type");
            return false;
        }
        if (lastDatePicker.getValue() == null) {
            showErrorAlert("Please select last maintained date");
            return false;
        }
        if (txtEmployeeName.getText().trim().isEmpty()) {
            showErrorAlert("Please enter employee name");
            return false;
        }
        if (cmbRoomNumber.getValue() == null) {
            showErrorAlert("Please select room number");
            return false;
        }
        if (cmbAction.getValue() == null) {
            showErrorAlert("Please select action");
            return false;
        }
        return true;
    }

    private void setStatus(String message, String color) {
        lblStatus.setText(message);
        lblStatus.setStyle("-fx-text-fill: " + color + ";");
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
        setStatus("Error: " + message, "red");
    }

    private void showSuccessAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}