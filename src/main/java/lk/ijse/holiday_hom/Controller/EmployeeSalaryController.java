package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.Node;
import lk.ijse.holiday_hom.Dto.EmployeeSalaryDto;
import lk.ijse.holiday_hom.Model.EmployeeSalaryModel;
import javafx.beans.value.ChangeListener;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EmployeeSalaryController {
    // UI Components
    @FXML private TextField txtEmployeeId;
    @FXML private TextField txtBasicSalary;
    @FXML private TextField txtAllowances;
    @FXML private TextField txtDeductions;
    @FXML private Label lblNetSalary;
    @FXML private TextField txtSearch;

    @FXML private Button btnSave;
    @FXML private Button btnUpdate;
    @FXML private Button btnDelete;
    @FXML private Button btnClear;
    @FXML private Button btnExport;
    @FXML private Button btnSearch;

    @FXML private TableView<EmployeeSalaryDto> tblSalary;
    @FXML private TableColumn<EmployeeSalaryDto, String> colSalaryId;
    @FXML private TableColumn<EmployeeSalaryDto, String> colEmployeeId;
    @FXML private TableColumn<EmployeeSalaryDto, String> colEmployeeName;
    @FXML private TableColumn<EmployeeSalaryDto, Double> colBasicSalary;
    @FXML private TableColumn<EmployeeSalaryDto, Double> colAllowances;
    @FXML private TableColumn<EmployeeSalaryDto, Double> colDeductions;
    @FXML private TableColumn<EmployeeSalaryDto, Double> colNetSalary;
    @FXML private TableColumn<EmployeeSalaryDto, LocalDateTime> colSalaryPaymentDate;

    @FXML private BarChart<String, Number> barChart;

    private final EmployeeSalaryModel salaryModel = new EmployeeSalaryModel();

    @FXML
    public void initialize() {
        setCellValueFactory();
        loadAllSalaries();
        loadBarChart();
        setEmployeeIdListener();
        setupAutoCalculation();
        setupTableContextMenu();
        setupSearch();
    }

    private void setCellValueFactory() {
        colSalaryId.setCellValueFactory(new PropertyValueFactory<>("salaryId"));
        colEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colEmployeeName.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colBasicSalary.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
        colAllowances.setCellValueFactory(new PropertyValueFactory<>("allowances"));
        colDeductions.setCellValueFactory(new PropertyValueFactory<>("deductions"));
        colNetSalary.setCellValueFactory(new PropertyValueFactory<>("netSalary"));
        colSalaryPaymentDate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));

        // Format payment date column
        colSalaryPaymentDate.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDateTime item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                }
            }
        });
    }

    private void loadAllSalaries() {
        try {
            List<EmployeeSalaryDto> dtoList = salaryModel.getAllSalaries();
            ObservableList<EmployeeSalaryDto> obList = FXCollections.observableArrayList(dtoList);
            tblSalary.setItems(obList);
        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void loadBarChart() {
        barChart.getData().clear();
        barChart.setAnimated(false);
        barChart.setLegendVisible(true);
        barChart.setTitle("Employee Salary Comparison");

        try {
            List<EmployeeSalaryDto> dtoList = salaryModel.getAllSalaries();

            XYChart.Series<String, Number> basicSeries = new XYChart.Series<>();
            basicSeries.setName("Basic Salary");

            XYChart.Series<String, Number> netSeries = new XYChart.Series<>();
            netSeries.setName("Net Salary");

            for (EmployeeSalaryDto dto : dtoList) {
                basicSeries.getData().add(new XYChart.Data<>(dto.getEmployeeId(), dto.getBasicSalary()));
                netSeries.getData().add(new XYChart.Data<>(dto.getEmployeeId(), dto.getNetSalary()));
            }

            barChart.getData().addAll(basicSeries, netSeries);

            // Apply CSS styling
            for (XYChart.Series<String, Number> series : barChart.getData()) {
                for (XYChart.Data<String, Number> data : series.getData()) {
                    Node node = data.getNode();
                    if (series.getName().equals("Basic Salary")) {
                        node.setStyle("-fx-bar-fill: #3498db;");
                    } else {
                        node.setStyle("-fx-bar-fill: #2ecc71;");
                    }
                }
            }
        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void setEmployeeIdListener() {
        txtEmployeeId.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                try {
                    String employeeName = salaryModel.getEmployeeName(newValue);
                    if (employeeName != null) {
                        new Tooltip("Employee: " + employeeName).show(
                                txtEmployeeId,
                                txtEmployeeId.getScene().getWindow().getX() + txtEmployeeId.getLayoutX(),
                                txtEmployeeId.getScene().getWindow().getY() + txtEmployeeId.getLayoutY() + 30
                        );
                    } else {
                        showAlert("Warning", "Employee not found", Alert.AlertType.WARNING);
                    }
                } catch (SQLException e) {
                    showAlert("Database Error", e.getMessage(), Alert.AlertType.ERROR);
                }
            }
        });
    }

    private void setupAutoCalculation() {
        ChangeListener<String> salaryCalculator = (observable, oldValue, newValue) -> calculateNetSalary();

        txtBasicSalary.textProperty().addListener(salaryCalculator);
        txtAllowances.textProperty().addListener(salaryCalculator);
        txtDeductions.textProperty().addListener(salaryCalculator);
    }

    private void calculateNetSalary() {
        try {
            double basic = txtBasicSalary.getText().isEmpty() ? 0 : Double.parseDouble(txtBasicSalary.getText());
            double allowances = txtAllowances.getText().isEmpty() ? 0 : Double.parseDouble(txtAllowances.getText());
            double deductions = txtDeductions.getText().isEmpty() ? 0 : Double.parseDouble(txtDeductions.getText());

            double netSalary = basic + allowances - deductions;
            lblNetSalary.setText(String.format("Net Salary: %.2f", netSalary));
        } catch (NumberFormatException e) {
            // Ignore while typing
        }
    }

    private void setupTableContextMenu() {
        ContextMenu contextMenu = new ContextMenu();
        MenuItem editItem = new MenuItem("Edit");
        MenuItem deleteItem = new MenuItem("Delete");

        editItem.setOnAction(event -> {
            EmployeeSalaryDto selected = tblSalary.getSelectionModel().getSelectedItem();
            if (selected != null) {
                loadSalaryToFields(selected);
            }
        });

        deleteItem.setOnAction(event -> btnDeleteOnAction(null));

        contextMenu.getItems().addAll(editItem, deleteItem);
        tblSalary.setContextMenu(contextMenu);
    }

    private void setupSearch() {
        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                List<EmployeeSalaryDto> filteredList = salaryModel.searchSalaries(newValue);
                tblSalary.setItems(FXCollections.observableArrayList(filteredList));
            } catch (SQLException e) {
                showAlert("Database Error", e.getMessage(), Alert.AlertType.ERROR);
            }
        });
    }

    private boolean validateInputs() {
        if (txtEmployeeId.getText().isEmpty() || txtBasicSalary.getText().isEmpty() ||
                txtAllowances.getText().isEmpty() || txtDeductions.getText().isEmpty()) {
            showAlert("Validation Error", "Please fill all fields", Alert.AlertType.ERROR);
            return false;
        }

        try {
            Double.parseDouble(txtBasicSalary.getText());
            Double.parseDouble(txtAllowances.getText());
            Double.parseDouble(txtDeductions.getText());
        } catch (NumberFormatException e) {
            showAlert("Validation Error", "Please enter valid numbers", Alert.AlertType.ERROR);
            return false;
        }

        return true;
    }

    private void loadSalaryToFields(EmployeeSalaryDto dto) {
        txtEmployeeId.setText(dto.getEmployeeId());
        txtBasicSalary.setText(String.valueOf(dto.getBasicSalary()));
        txtAllowances.setText(String.valueOf(dto.getAllowances()));
        txtDeductions.setText(String.valueOf(dto.getDeductions()));
    }

    private void clearFields() {
        txtEmployeeId.clear();
        txtBasicSalary.clear();
        txtAllowances.clear();
        txtDeductions.clear();
        lblNetSalary.setText("Net Salary: 0.00");
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        new Alert(type, message).show();
    }

    // Action handlers
    @FXML private void btnClearOnAction(ActionEvent event) { clearFields(); }

    @FXML private void btnDeleteOnAction(ActionEvent event) {
        EmployeeSalaryDto selectedDto = tblSalary.getSelectionModel().getSelectedItem();

        if (selectedDto == null) {
            showAlert("Error", "Please select a salary record to delete", Alert.AlertType.ERROR);
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this salary record?");
        if (confirmation.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                if (salaryModel.deleteSalary(selectedDto.getSalaryId())) {
                    showAlert("Success", "Salary record deleted!", Alert.AlertType.INFORMATION);
                    clearFields();
                    loadAllSalaries();
                    loadBarChart();
                }
            } catch (SQLException e) {
                showAlert("Database Error", e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }

    @FXML private void btnSaveOnAction(ActionEvent event) {
        if (!validateInputs()) return;

        try {
            String employeeId = txtEmployeeId.getText();
            String employeeName = salaryModel.getEmployeeName(employeeId);

            if (employeeName == null) {
                showAlert("Error", "Invalid Employee ID", Alert.AlertType.ERROR);
                return;
            }

            double basicSalary = Double.parseDouble(txtBasicSalary.getText());
            double allowances = Double.parseDouble(txtAllowances.getText());
            double deductions = Double.parseDouble(txtDeductions.getText());
            double netSalary = basicSalary + allowances - deductions;

            EmployeeSalaryDto dto = new EmployeeSalaryDto(
                    salaryModel.generateNextSalaryId(),
                    employeeId,
                    employeeName,
                    basicSalary,
                    allowances,
                    deductions,
                    netSalary,
                    LocalDateTime.now()
            );

            if (salaryModel.saveSalary(dto)) {
                showAlert("Success", "Salary saved successfully!", Alert.AlertType.INFORMATION);
                clearFields();
                loadAllSalaries();
                loadBarChart();
            }
        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML private void btnUpdateOnAction(ActionEvent event) {
        EmployeeSalaryDto selectedDto = tblSalary.getSelectionModel().getSelectedItem();

        if (selectedDto == null) {
            showAlert("Error", "Please select a salary record to update", Alert.AlertType.ERROR);
            return;
        }

        if (!validateInputs()) return;

        try {
            String employeeId = txtEmployeeId.getText();
            String employeeName = salaryModel.getEmployeeName(employeeId);

            if (employeeName == null) {
                showAlert("Error", "Invalid Employee ID", Alert.AlertType.ERROR);
                return;
            }

            EmployeeSalaryDto dto = new EmployeeSalaryDto(
                    selectedDto.getSalaryId(),
                    employeeId,
                    employeeName,
                    Double.parseDouble(txtBasicSalary.getText()),
                    Double.parseDouble(txtAllowances.getText()),
                    Double.parseDouble(txtDeductions.getText()),
                    Double.parseDouble(lblNetSalary.getText().replace("Net Salary: ", "")),
                    selectedDto.getPaymentDate()
            );

            if (salaryModel.updateSalary(dto)) {
                showAlert("Success", "Salary updated successfully!", Alert.AlertType.INFORMATION);
                clearFields();
                loadAllSalaries();
                loadBarChart();
            }
        } catch (SQLException e) {
            showAlert("Database Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML private void btnExportOnAction(ActionEvent event) {
        showAlert("Info", "Export functionality will be implemented here", Alert.AlertType.INFORMATION);
    }

    @FXML private void tblSalaryOnMouseClicked(javafx.scene.input.MouseEvent event) {
        EmployeeSalaryDto selectedDto = tblSalary.getSelectionModel().getSelectedItem();
        if (selectedDto != null) {
            loadSalaryToFields(selectedDto);
        }
    }
}