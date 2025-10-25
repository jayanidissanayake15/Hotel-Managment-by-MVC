package lk.ijse.holiday_hom.Controller;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import lk.ijse.holiday_hom.Dto.EmployeeAddDto;
import lk.ijse.holiday_hom.Model.EmployeeAddModel;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class EmployeeAddController {
    @FXML
    private Label lblEmpId;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtNIC;

    @FXML
    private TextField txtEMAIL;

    @FXML
    private ComboBox<String> txtJobRole;

    @FXML
    private TextField txtContact;

    @FXML
    private ComboBox<String> cmbGender;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtSearch;

    @FXML
    private TableView<EmployeeAddDto> tblEmployee;

    @FXML
    private TableColumn<EmployeeAddDto, String> colId;

    @FXML
    private TableColumn<EmployeeAddDto, String> colName;

    @FXML
    private TableColumn<EmployeeAddDto, String> colNIC;

    @FXML
    private TableColumn<EmployeeAddDto, String> colContact;

    @FXML
    private TableColumn<EmployeeAddDto, String> colEmail;

    @FXML
    private TableColumn<EmployeeAddDto, String> colGender;

    @FXML
    private TableColumn<EmployeeAddDto, String> colJobRole;

    @FXML
    private TableColumn<EmployeeAddDto, String> colAddress;

    @FXML
    private TableColumn<EmployeeAddDto, LocalDate> colCreatedAt;

    @FXML
    private AnchorPane mainContentPane; // Added this field to match navigation methods

    private EmployeeAddModel empModel = new EmployeeAddModel();

    public void initialize() {
        setCellValueFactory();
        loadAllEmployees();
        loadJobRoles();
        loadGender();
        generateNextEmpId();

        tblEmployee.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                setDataToFields(newSelection);
            }
        });
    }

    private void setCellValueFactory() {
        colId.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmpId()));
        colName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        colNIC.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNic()));
        colContact.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getContact()));
        colEmail.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
        colGender.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getGender()));
        colJobRole.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getJobRole()));
        colAddress.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getAddress()));
        colCreatedAt.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCreatedAt()));
    }

    private void loadAllEmployees() {
        try {
            List<EmployeeAddDto> dtoList = empModel.getAllEmployees();
            ObservableList<EmployeeAddDto> obList = FXCollections.observableArrayList(dtoList);
            tblEmployee.setItems(obList);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load employees: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    private void loadJobRoles() {
        ObservableList<String> obList = FXCollections.observableArrayList(
                "Manager", "Developer", "Designer", "Accountant", "HR", "Receptionist", "Other"
        );
        txtJobRole.setItems(obList);
    }

    private void loadGender() {
        ObservableList<String> obList = FXCollections.observableArrayList(
                "Male", "Female", "Other"
        );
        cmbGender.setItems(obList);
    }

    private void generateNextEmpId() {
        try {
            String empId = empModel.generateNextEmpId();
            lblEmpId.setText(empId);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to generate employee ID: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            if (!validateFields()) return;

            EmployeeAddDto dto = new EmployeeAddDto(
                    lblEmpId.getText(),
                    txtName.getText(),
                    txtNIC.getText(),
                    txtEMAIL.getText(),
                    txtJobRole.getValue(),
                    txtContact.getText(),
                    cmbGender.getValue(),
                    txtAddress.getText(),
                    LocalDate.now()
            );

            boolean isSaved = empModel.saveEmployee(dto);
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Employee saved successfully!").show();
                clearFields();
                generateNextEmpId();
                loadAllEmployees();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to save employee: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            if (!validateFields() || lblEmpId.getText().isEmpty() || lblEmpId.getText().equals("Auto Generated")) {
                new Alert(Alert.AlertType.ERROR, "Please select an employee first").show();
                return;
            }

            EmployeeAddDto dto = new EmployeeAddDto(
                    lblEmpId.getText(),
                    txtName.getText(),
                    txtNIC.getText(),
                    txtEMAIL.getText(),
                    txtJobRole.getValue(),
                    txtContact.getText(),
                    cmbGender.getValue(),
                    txtAddress.getText(),
                    null
            );

            boolean isUpdated = empModel.updateEmployee(dto);
            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Employee updated successfully!").show();
                clearFields();
                generateNextEmpId();
                loadAllEmployees();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to update employee: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String empId = lblEmpId.getText();
        if (empId.isEmpty() || empId.equals("Auto Generated")) {
            new Alert(Alert.AlertType.ERROR, "Please select an employee first").show();
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this employee?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = confirmation.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                boolean isDeleted = empModel.deleteEmployee(empId);
                if (isDeleted) {
                    new Alert(Alert.AlertType.INFORMATION, "Employee deleted successfully!").show();
                    clearFields();
                    generateNextEmpId();
                    loadAllEmployees();
                }
            } catch (SQLException e) {
                new Alert(Alert.AlertType.ERROR, "Failed to delete employee: " + e.getMessage()).show();
                e.printStackTrace();
            }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        clearFields();
        generateNextEmpId();
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
        String searchTerm = txtSearch.getText().trim();
        if (searchTerm.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter NIC or Contact number").show();
            return;
        }

        try {
            EmployeeAddDto dto = empModel.searchEmployee(searchTerm);
            if (dto != null) {
                setDataToFields(dto);
            } else {
                new Alert(Alert.AlertType.INFORMATION, "No employee found").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Search failed: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    private void setDataToFields(EmployeeAddDto dto) {
        lblEmpId.setText(dto.getEmpId());
        txtName.setText(dto.getName());
        txtNIC.setText(dto.getNic());
        txtEMAIL.setText(dto.getEmail());
        txtJobRole.setValue(dto.getJobRole());
        txtContact.setText(dto.getContact());
        cmbGender.setValue(dto.getGender());
        txtAddress.setText(dto.getAddress());
    }

    private boolean validateFields() {
        if (txtName.getText().isEmpty() || txtNIC.getText().isEmpty() ||
                txtEMAIL.getText().isEmpty() || txtJobRole.getValue() == null ||
                txtContact.getText().isEmpty() || cmbGender.getValue() == null ||
                txtAddress.getText().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please fill all fields").show();
            return false;
        }
        return true;
    }

    private void clearFields() {
        txtName.clear();
        txtNIC.clear();
        txtEMAIL.clear();
        txtJobRole.setValue(null);
        txtContact.clear();
        cmbGender.setValue(null);
        txtAddress.clear();
        txtSearch.clear();
    }

    @FXML
    public void btnEmployeeArrival(ActionEvent event) {
        navigateTo("/view/EmployeeArrivalPage.fxml");
    }

    @FXML
    public void btnSalary(ActionEvent event) {
        navigateTo("/view/EmployeeSalaryPage.fxml");
    }

    private void navigateTo(String path) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(path));
            mainContentPane.getChildren().clear();
            mainContentPane.getChildren().add(root);
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load page: " + e.getMessage()).show();
        }
    }
}