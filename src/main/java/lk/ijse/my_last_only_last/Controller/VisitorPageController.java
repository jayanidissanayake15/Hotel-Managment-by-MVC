package lk.ijse.my_last_only_last.Controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lk.ijse.my_last_only_last.Dto.VisitorPageDto;
import lk.ijse.my_last_only_last.Model.VisitorModel;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class VisitorPageController {
    @FXML private TextField txtSearch, txtName, txtContact, txtNIC, txtAddress, txtEmail;
    @FXML private Button btnSave, btnDelete, btnUpdate, btnReset;
    @FXML private TableView<VisitorPageDto> tblVisitor;
    @FXML private TableColumn<VisitorPageDto, String> colId, colName, colContact, colNIC, colAddress, colEmail, colDateCreated;

    private ObservableList<VisitorPageDto> visitorList = FXCollections.observableArrayList();
    private String selectedVisitorId;

    public void initialize() {
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getId()));
        colName.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));
        colContact.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getContact()));
        colNIC.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNic()));
        colAddress.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAddress()));
        colEmail.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));
        colDateCreated.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDateCreated().toString()));

        loadVisitors();
        tblVisitor.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) setFields(newVal);
        });

        txtSearch.setOnKeyReleased(event -> searchVisitor());
    }

    private void loadVisitors() {
        try {
            List<VisitorPageDto> list = VisitorModel.getAllVisitor();
            visitorList = FXCollections.observableArrayList(list);
            tblVisitor.setItems(visitorList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void setFields(VisitorPageDto dto) {
        selectedVisitorId = dto.getId();
        txtName.setText(dto.getName());
        txtContact.setText(dto.getContact());
        txtNIC.setText(dto.getNic());
        txtAddress.setText(dto.getAddress());
        txtEmail.setText(dto.getEmail());
    }

    @FXML
    private void searchVisitor() {
        String text = txtSearch.getText().toLowerCase();
        ObservableList<VisitorPageDto> filtered = visitorList.stream()
                .filter(v -> v.getId().toLowerCase().contains(text)
                        || v.getName().toLowerCase().contains(text)
                        || v.getEmail().toLowerCase().contains(text)
                        || v.getNic().toLowerCase().contains(text))
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
        tblVisitor.setItems(filtered);
    }

    @FXML
    private void saveVisitor() {
        try {
            String id = VisitorModel.generateNextVisitorId();
            VisitorPageDto dto = new VisitorPageDto(id, txtName.getText(), txtContact.getText(), txtNIC.getText(), txtEmail.getText(), txtAddress.getText(), null);
            if (VisitorModel.saveVisitor(dto)) {
                loadVisitors();
                clearFields();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void updateVisitor() {
        try {
            VisitorPageDto dto = new VisitorPageDto(selectedVisitorId, txtName.getText(), txtContact.getText(), txtNIC.getText(), txtEmail.getText(), txtAddress.getText(), null);
            if (VisitorModel.updateVisitor(dto)) {
                loadVisitors();
                clearFields();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void deleteVisitor() {
        try {
            if (VisitorModel.deleteVisitor(selectedVisitorId)) {
                loadVisitors();
                clearFields();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void resetVisitor() {
        clearFields();
    }

    private void clearFields() {
        txtName.clear();
        txtContact.clear();
        txtNIC.clear();
        txtEmail.clear();
        txtAddress.clear();
        txtSearch.clear();
        selectedVisitorId = null;
        tblVisitor.getSelectionModel().clearSelection();
    }
}