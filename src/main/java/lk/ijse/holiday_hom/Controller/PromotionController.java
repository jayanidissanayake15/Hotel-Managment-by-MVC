package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.holiday_hom.Dto.PromotionDto;
import lk.ijse.holiday_hom.Model.PromotionModel;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PromotionController {
    @FXML
    private TextField txtPromotionID;

    @FXML
    private TextField txtPromotionName;

    @FXML
    private TextField txtDiscountRate;

    @FXML
    private DatePicker dpValidityPeriod;

    @FXML
    private ComboBox<String> cmbBookingID;

    @FXML
    private ComboBox<String> cmbVisitorID;

    @FXML
    private TableView<PromotionDto> tblPromotions;

    @FXML
    private TableColumn<?, ?> colPromotionID;

    @FXML
    private TableColumn<?, ?> colPromotionName;

    @FXML
    private TableColumn<?, ?> colDiscountRate;

    @FXML
    private TableColumn<?, ?> colValidityPeriod;

    @FXML
    private TableColumn<?, ?> colBookingID;

    @FXML
    private TableColumn<?, ?> colVisitorID;

    @FXML
    private TableColumn<?, ?> colDateCreated;

    @FXML
    private Label lblStatus;

    private PromotionModel promotionModel = new PromotionModel();

    public void initialize() {
        setCellValueFactory();
        loadAllPromotions();
        generateNextPromotionId();
        loadBookingIds();
        loadVisitorIds();
    }

    private void setCellValueFactory() {
        colPromotionID.setCellValueFactory(new PropertyValueFactory<>("promotionId"));
        colPromotionName.setCellValueFactory(new PropertyValueFactory<>("promotionName"));
        colDiscountRate.setCellValueFactory(new PropertyValueFactory<>("discountRate"));
        colValidityPeriod.setCellValueFactory(new PropertyValueFactory<>("validityPeriod"));
        colBookingID.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        colVisitorID.setCellValueFactory(new PropertyValueFactory<>("visitorId"));
        colDateCreated.setCellValueFactory(new PropertyValueFactory<>("dateCreated"));
    }

    private void loadAllPromotions() {
        try {
            List<PromotionDto> promotionList = promotionModel.getAllPromotions();
            ObservableList<PromotionDto> obList = FXCollections.observableArrayList(promotionList);
            tblPromotions.setItems(obList);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void generateNextPromotionId() {
        try {
            String promotionId = promotionModel.generateNextPromotionId();
            txtPromotionID.setText(promotionId);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadBookingIds() {
        // In a real application, you would load these from the database
        ObservableList<String> obList = FXCollections.observableArrayList(
                "B001", "B002", "B003", "B004", "B005"
        );
        cmbBookingID.setItems(obList);
    }

    private void loadVisitorIds() {
        // In a real application, you would load these from the database
        ObservableList<String> obList = FXCollections.observableArrayList(
                "V001", "V002", "V003", "V004", "V005"
        );
        cmbVisitorID.setItems(obList);
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearFields();
        generateNextPromotionId();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String promotionId = txtPromotionID.getText();

        try {
            boolean isDeleted = promotionModel.deletePromotion(promotionId);
            if (isDeleted) {
                new Alert(Alert.AlertType.CONFIRMATION, "Promotion deleted!").show();
                clearFields();
                loadAllPromotions();
                generateNextPromotionId();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            PromotionDto dto = getPromotionData();
            boolean isSaved = promotionModel.savePromotion(dto);

            if (isSaved) {
                new Alert(Alert.AlertType.CONFIRMATION, "Promotion saved!").show();
                clearFields();
                loadAllPromotions();
                generateNextPromotionId();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            PromotionDto dto = getPromotionData();
            boolean isUpdated = promotionModel.updatePromotion(dto);

            if (isUpdated) {
                new Alert(Alert.AlertType.CONFIRMATION, "Promotion updated!").show();
                clearFields();
                loadAllPromotions();
                generateNextPromotionId();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private PromotionDto getPromotionData() {
        return new PromotionDto(
                txtPromotionID.getText(),
                txtPromotionName.getText(),
                Double.parseDouble(txtDiscountRate.getText()),
                dpValidityPeriod.getValue(),
                cmbBookingID.getValue(),
                cmbVisitorID.getValue(),
                LocalDate.now()
        );
    }

    private void clearFields() {
        txtPromotionName.clear();
        txtDiscountRate.clear();
        dpValidityPeriod.setValue(null);
        cmbBookingID.setValue(null);
        cmbVisitorID.setValue(null);
    }

    @FXML
    void tblPromotionsOnMouseClicked(javafx.scene.input.MouseEvent mouseEvent) {
        PromotionDto selectedPromotion = tblPromotions.getSelectionModel().getSelectedItem();

        if (selectedPromotion != null) {
            txtPromotionID.setText(selectedPromotion.getPromotionId());
            txtPromotionName.setText(selectedPromotion.getPromotionName());
            txtDiscountRate.setText(String.valueOf(selectedPromotion.getDiscountRate()));
            dpValidityPeriod.setValue(selectedPromotion.getValidityPeriod());
            cmbBookingID.setValue(selectedPromotion.getBookingId());
            cmbVisitorID.setValue(selectedPromotion.getVisitorId());
        }
    }
}