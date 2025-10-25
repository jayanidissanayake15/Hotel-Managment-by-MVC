package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lk.ijse.holiday_hom.Dto.EmployeeArrivalDto;
import lk.ijse.holiday_hom.Model.EmployeeArrivalModel;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class EmployeeArrivalPageController {

    @FXML private TextField txtEmployeeId;
    @FXML private DatePicker datePicker;
    @FXML private TextField txtInTime;
    @FXML private TextField txtOutTime;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TableView<EmployeeArrivalDto> tblArrival;
    @FXML private TableColumn<EmployeeArrivalDto, String> colId;
    @FXML private TableColumn<EmployeeArrivalDto, String> colDate;
    @FXML private TableColumn<EmployeeArrivalDto, String> colIn;
    @FXML private TableColumn<EmployeeArrivalDto, String> colOut;
    @FXML private TableColumn<EmployeeArrivalDto, String> colStatus;

    public void initialize() {
        // Initialize status ComboBox
        cmbStatus.getItems().addAll("Present", "Late", "Absent", "On Leave");

        // Set cell value factories
        colId.setCellValueFactory(cellData -> cellData.getValue().employeeIdProperty());
        colDate.setCellValueFactory(cellData -> cellData.getValue().dateProperty());
        colIn.setCellValueFactory(cellData -> cellData.getValue().inTimeProperty());
        colOut.setCellValueFactory(cellData -> cellData.getValue().outTimeProperty());
        colStatus.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

        loadTable();

        // Add listener for table selection
        tblArrival.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        setData(newValue);
                    }
                });
    }

    private void setData(EmployeeArrivalDto dto) {
        txtEmployeeId.setText(dto.getEmployeeId());
        datePicker.setValue(LocalDate.parse(dto.getDate()));
        txtInTime.setText(dto.getInTime());
        txtOutTime.setText(dto.getOutTime());
        cmbStatus.setValue(dto.getStatus());
    }

    private void loadTable() {
        try {
            List<EmployeeArrivalDto> list = EmployeeArrivalModel.getAll();
            ObservableList<EmployeeArrivalDto> data = FXCollections.observableArrayList(list);
            tblArrival.setItems(data);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load data: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void onSave() {
        try {
            if (validateInput()) {
                EmployeeArrivalDto dto = new EmployeeArrivalDto(
                        txtEmployeeId.getText(),
                        datePicker.getValue().toString(),
                        txtInTime.getText(),
                        txtOutTime.getText(),
                        cmbStatus.getValue()
                );

                if (EmployeeArrivalModel.save(dto)) {
                    new Alert(Alert.AlertType.INFORMATION, "Saved successfully!").show();
                    clearFields();
                    loadTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Save Failed!").show();
                }
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void onUpdate() {
        try {
            if (validateInput()) {
                EmployeeArrivalDto dto = new EmployeeArrivalDto(
                        txtEmployeeId.getText(),
                        datePicker.getValue().toString(),
                        txtInTime.getText(),
                        txtOutTime.getText(),
                        cmbStatus.getValue()
                );

                if (EmployeeArrivalModel.update(dto)) {
                    new Alert(Alert.AlertType.INFORMATION, "Updated successfully!").show();
                    clearFields();
                    loadTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Update Failed!").show();
                }
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void onDelete() {
        try {
            String id = txtEmployeeId.getText();
            if (id.isEmpty()) {
                new Alert(Alert.AlertType.ERROR, "Please enter Employee ID").show();
                return;
            }

            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this record?", ButtonType.YES, ButtonType.NO);
            confirmation.showAndWait();

            if (confirmation.getResult() == ButtonType.YES) {
                if (EmployeeArrivalModel.delete(id)) {
                    new Alert(Alert.AlertType.INFORMATION, "Deleted successfully!").show();
                    clearFields();
                    loadTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Delete Failed!").show();
                }
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void onClear() {
        clearFields();
    }

    private boolean validateInput() {
        if (txtEmployeeId.getText().isEmpty()) {
            showError("Please enter Employee ID");
            return false;
        }
        if (datePicker.getValue() == null) {
            showError("Please select a date");
            return false;
        }
        if (cmbStatus.getValue() == null) {
            showError("Please select status");
            return false;
        }
        return true;
    }

    private void showError(String message) {
        new Alert(Alert.AlertType.ERROR, message).show();
    }

    private void clearFields() {
        txtEmployeeId.clear();
        datePicker.setValue(null);
        txtInTime.clear();
        txtOutTime.clear();
        cmbStatus.setValue(null);
        tblArrival.getSelectionModel().clearSelection();
    }
}