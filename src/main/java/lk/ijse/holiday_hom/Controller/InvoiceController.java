package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.holiday_hom.Dto.InvoiceDto;
import lk.ijse.holiday_hom.Model.InvoiceModel;

import java.sql.SQLException;
import java.util.List;

public class InvoiceController {
    @FXML
    private TextField txtInvoiceNumber;

    @FXML
    private ComboBox<String> cmbBookingId;

    @FXML
    private ComboBox<String> cmbVisitorId;

    @FXML
    private ComboBox<String> cmbServiceId;

    @FXML
    private DatePicker dtIssueDate;

    @FXML
    private DatePicker dtDueDate;

    @FXML
    private ComboBox<String> cmbPaymentStatus;

    @FXML
    private TextField txtTotalAmount;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnClear;

    @FXML
    private TableView<InvoiceDto> tblInvoices;

    @FXML
    private TableColumn<?, ?> colInvoiceNo;

    @FXML
    private TableColumn<?, ?> colBookingId;

    @FXML
    private TableColumn<?, ?> colVisitorId;

    @FXML
    private TableColumn<?, ?> colServiceId;

    @FXML
    private TableColumn<?, ?> colIssueDate;

    @FXML
    private TableColumn<?, ?> colDueDate;

    @FXML
    private TableColumn<?, ?> colPaymentStatus;

    @FXML
    private TableColumn<?, ?> colTotalAmount;

    private InvoiceModel invoiceModel = new InvoiceModel();

    public void initialize() {
        setCellValueFactory();
        loadAllInvoices();
        loadBookingIds();
        loadVisitorIds();
        loadServiceIds();
        setPaymentStatus();
    }

    private void setCellValueFactory() {
        colInvoiceNo.setCellValueFactory(new PropertyValueFactory<>("invoiceNumber"));
        colBookingId.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        colVisitorId.setCellValueFactory(new PropertyValueFactory<>("visitorId"));
        colServiceId.setCellValueFactory(new PropertyValueFactory<>("serviceId"));
        colIssueDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colPaymentStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));
        colTotalAmount.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
    }

    private void loadAllInvoices() {
        try {
            ObservableList<InvoiceDto> obList = FXCollections.observableArrayList();
            List<InvoiceDto> dtoList = invoiceModel.getAllInvoices();

            for (InvoiceDto dto : dtoList) {
                obList.add(dto);
            }
            tblInvoices.setItems(obList);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadBookingIds() {
        try {
            ObservableList<String> obList = FXCollections.observableArrayList();
            List<String> ids = invoiceModel.getAllBookingIds();

            for (String id : ids) {
                obList.add(id);
            }
            cmbBookingId.setItems(obList);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadVisitorIds() {
        try {
            ObservableList<String> obList = FXCollections.observableArrayList();
            List<String> ids = invoiceModel.getAllVisitorIds();

            for (String id : ids) {
                obList.add(id);
            }
            cmbVisitorId.setItems(obList);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadServiceIds() {
        try {
            ObservableList<String> obList = FXCollections.observableArrayList();
            List<String> ids = invoiceModel.getAllServiceIds();

            for (String id : ids) {
                obList.add(id);
            }
            cmbServiceId.setItems(obList);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void setPaymentStatus() {
        ObservableList<String> status = FXCollections.observableArrayList(
                "Pending", "Paid", "Overdue", "Cancelled"
        );
        cmbPaymentStatus.setItems(status);
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearFields();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String invoiceNumber = txtInvoiceNumber.getText();

        try {
            boolean isDeleted = invoiceModel.deleteInvoice(invoiceNumber);

            if (isDeleted) {
                new Alert(Alert.AlertType.CONFIRMATION, "Invoice deleted!").show();
                clearFields();
                loadAllInvoices();
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete failed!").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            InvoiceDto dto = getInvoiceData();
            boolean isSaved = invoiceModel.saveInvoice(dto);

            if (isSaved) {
                new Alert(Alert.AlertType.CONFIRMATION, "Invoice saved!").show();
                clearFields();
                loadAllInvoices();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            InvoiceDto dto = getInvoiceData();
            boolean isUpdated = invoiceModel.updateInvoice(dto);

            if (isUpdated) {
                new Alert(Alert.AlertType.CONFIRMATION, "Invoice updated!").show();
                clearFields();
                loadAllInvoices();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void tblInvoiceOnMouseClicked(javafx.scene.input.MouseEvent mouseEvent) {
        InvoiceDto selectedItem = tblInvoices.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            txtInvoiceNumber.setText(selectedItem.getInvoiceNumber());
            cmbBookingId.setValue(selectedItem.getBookingId());
            cmbVisitorId.setValue(selectedItem.getVisitorId());
            cmbServiceId.setValue(selectedItem.getServiceId());
            dtIssueDate.setValue(selectedItem.getIssueDate());
            dtDueDate.setValue(selectedItem.getDueDate());
            cmbPaymentStatus.setValue(selectedItem.getPaymentStatus());
            txtTotalAmount.setText(String.valueOf(selectedItem.getTotalAmount()));
        }
    }

    private InvoiceDto getInvoiceData() {
        return new InvoiceDto(
                txtInvoiceNumber.getText(),
                cmbBookingId.getValue(),
                cmbVisitorId.getValue(),
                cmbServiceId.getValue(),
                dtIssueDate.getValue(),
                dtDueDate.getValue(),
                cmbPaymentStatus.getValue(),
                Double.parseDouble(txtTotalAmount.getText())
        );
    }

    private void clearFields() {
        txtInvoiceNumber.clear();
        cmbBookingId.getSelectionModel().clearSelection();
        cmbVisitorId.getSelectionModel().clearSelection();
        cmbServiceId.getSelectionModel().clearSelection();
        dtIssueDate.setValue(null);
        dtDueDate.setValue(null);
        cmbPaymentStatus.getSelectionModel().clearSelection();
        txtTotalAmount.clear();
    }
}