package lk.ijse.holiday_hom.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.holiday_hom.Dto.BookingDto;
import lk.ijse.holiday_hom.Model.BookingModel;

import java.sql.SQLException;
import java.util.List;

public class BookingPageController {
    @FXML private TextField txtBookingSearch;
    @FXML private TextField txtVisitorId;
    @FXML private DatePicker dateBooking;
    @FXML private ComboBox<String> comboxStatus;
    @FXML private ComboBox<String> cmdRoomNumber;
    @FXML private ComboBox<Integer> cmdMemberCount;
    @FXML private ComboBox<String> cmdPramotionId;
    @FXML private DatePicker dateCheckin;
    @FXML private TextField txtCheckinTime;
    @FXML private DatePicker dateCheckout;
    @FXML private TextField txtCheckOutTime;
    @FXML private ComboBox<String> comboxPayment;
    @FXML private TextField txtPayment;

    @FXML private TableView<BookingDto> tblBooking;
    @FXML private TableColumn<?, ?> colBookId;
    @FXML private TableColumn<?, ?> colBookDate;
    @FXML private TableColumn<?, ?> colBookStatus;
    @FXML private TableColumn<?, ?> colRoomStatus;
    @FXML private TableColumn<?, ?> colCheckinDate;
    @FXML private TableColumn<?, ?> colCheckoutDate;
    @FXML private TableColumn<?, ?> colCheckinTime;
    @FXML private TableColumn<?, ?> colVisitorId;
    @FXML private TableColumn<?, ?> colPayementStatus;
    @FXML private TableColumn<?, ?> colPayment;

    private final BookingModel bookingModel = new BookingModel();

    public void initialize() {
        setCellValueFactory();
        loadAllBookings();
        loadComboBoxes();
        setTableSelectionListener();
    }

    private void setCellValueFactory() {
        colBookId.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        colBookDate.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        colBookStatus.setCellValueFactory(new PropertyValueFactory<>("bookingStatus"));
        colRoomStatus.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        colCheckinDate.setCellValueFactory(new PropertyValueFactory<>("checkinDate"));
        colCheckoutDate.setCellValueFactory(new PropertyValueFactory<>("checkoutDate"));
        colCheckinTime.setCellValueFactory(new PropertyValueFactory<>("checkinTime"));
        colVisitorId.setCellValueFactory(new PropertyValueFactory<>("visitorId"));
        colPayementStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));
        colPayment.setCellValueFactory(new PropertyValueFactory<>("paymentAmount"));
    }

    private void loadAllBookings() {
        try {
            List<BookingDto> bookingList = bookingModel.getAllBookings();
            tblBooking.setItems(FXCollections.observableArrayList(bookingList));
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load bookings: " + e.getMessage()).show();
        }
    }

    private void loadComboBoxes() {
        ObservableList<String> statusList = FXCollections.observableArrayList(
                "Confirmed", "Pending", "Cancelled", "Completed");
        comboxStatus.setItems(statusList);

        ObservableList<String> paymentList = FXCollections.observableArrayList(
                "Paid", "Pending", "Partial", "Refunded");
        comboxPayment.setItems(paymentList);

        ObservableList<Integer> memberCountList = FXCollections.observableArrayList(1, 2, 3, 4, 5, 6);
        cmdMemberCount.setItems(memberCountList);

        // Load room numbers and promotions (you'll need to implement these models)
        // ObservableList<String> roomNumbers = roomModel.getAllRoomNumbers();
        // cmdRoomNumber.setItems(roomNumbers);

        // ObservableList<String> promotionIds = promotionModel.getAllPromotionIds();
        // cmdPramotionId.setItems(promotionIds);
    }

    private void setTableSelectionListener() {
        tblBooking.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                setFields(newSelection);
            }
        });
    }

    @FXML
    void searchBooking(ActionEvent event) {
        String searchTerm = txtBookingSearch.getText().trim();
        if (searchTerm.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter booking ID").show();
            return;
        }

        try {
            BookingDto dto = bookingModel.searchBooking(searchTerm);
            if (dto != null) {
                setFields(dto);
            } else {
                new Alert(Alert.AlertType.INFORMATION, "Booking Not Found").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void addBooking(ActionEvent event) {
        if (!validateFields()) return;

        try {
            BookingDto dto = getBookingDtoFromFields();
            dto.setBookingId(bookingModel.generateNextBookingId());

            if (bookingModel.saveBooking(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Booking Saved!").show();
                clearFields();
                loadAllBookings();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to save booking: " + e.getMessage()).show();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid payment amount format").show();
        }
    }

    @FXML
    void updateBooking(ActionEvent event) {
        BookingDto selectedBooking = tblBooking.getSelectionModel().getSelectedItem();

        if (selectedBooking == null) {
            new Alert(Alert.AlertType.ERROR, "Please select a booking first").show();
            return;
        }

        if (!validateFields()) return;

        try {
            BookingDto dto = getBookingDtoFromFields();
            dto.setBookingId(selectedBooking.getBookingId());

            if (bookingModel.updateBooking(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Booking Updated!").show();
                loadAllBookings();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to update booking: " + e.getMessage()).show();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid payment amount format").show();
        }
    }

    @FXML
    void deleteBooking(ActionEvent event) {
        BookingDto selectedBooking = tblBooking.getSelectionModel().getSelectedItem();

        if (selectedBooking == null) {
            new Alert(Alert.AlertType.ERROR, "Please select a booking first").show();
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this booking?", ButtonType.YES, ButtonType.NO);
        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try {
                    if (bookingModel.deleteBooking(selectedBooking.getBookingId())) {
                        new Alert(Alert.AlertType.INFORMATION, "Booking Deleted!").show();
                        clearFields();
                        loadAllBookings();
                    }
                } catch (SQLException e) {
                    new Alert(Alert.AlertType.ERROR, "Failed to delete booking: " + e.getMessage()).show();
                }
            }
        });
    }

    @FXML
    void resetBooking(ActionEvent event) {
        clearFields();
        tblBooking.getSelectionModel().clearSelection();
    }

    @FXML
    void handlevBookingDate(ActionEvent event) {
        // Handle booking date change if needed
    }

    @FXML
    void handleCheckinDate(ActionEvent event) {
        // Handle checkin date change if needed
    }

    @FXML
    void handlevCheckinDatetime(ActionEvent event) {
        // Handle checkout date change if needed
    }

    private BookingDto getBookingDtoFromFields() {
        return new BookingDto(
                null, // ID will be set by calling method
                txtVisitorId.getText(),
                dateBooking.getValue(),
                comboxStatus.getValue(),
                cmdRoomNumber.getValue(),
                cmdMemberCount.getValue(),
                cmdPramotionId.getValue(),
                dateCheckin.getValue(),
                txtCheckinTime.getText(),
                dateCheckout.getValue(),
                txtCheckOutTime.getText(),
                comboxPayment.getValue(),
                Double.parseDouble(txtPayment.getText())
        );
    }

    private void setFields(BookingDto dto) {
        txtVisitorId.setText(dto.getVisitorId());
        dateBooking.setValue(dto.getBookingDate());
        comboxStatus.setValue(dto.getBookingStatus());
        cmdRoomNumber.setValue(dto.getRoomNumber());
        cmdMemberCount.setValue(dto.getMemberCount());
        cmdPramotionId.setValue(dto.getPromotionId());
        dateCheckin.setValue(dto.getCheckinDate());
        txtCheckinTime.setText(dto.getCheckinTime());
        dateCheckout.setValue(dto.getCheckoutDate());
        txtCheckOutTime.setText(dto.getCheckoutTime());
        comboxPayment.setValue(dto.getPaymentStatus());
        txtPayment.setText(String.valueOf(dto.getPaymentAmount()));
    }

    private void clearFields() {
        txtBookingSearch.clear();
        txtVisitorId.clear();
        dateBooking.setValue(null);
        comboxStatus.setValue(null);
        cmdRoomNumber.setValue(null);
        cmdMemberCount.setValue(null);
        cmdPramotionId.setValue(null);
        dateCheckin.setValue(null);
        txtCheckinTime.clear();
        dateCheckout.setValue(null);
        txtCheckOutTime.clear();
        comboxPayment.setValue(null);
        txtPayment.clear();
    }

    private boolean validateFields() {
        if (txtVisitorId.getText().isEmpty() ||
                dateBooking.getValue() == null ||
                comboxStatus.getValue() == null ||
                cmdRoomNumber.getValue() == null ||
                cmdMemberCount.getValue() == null ||
                dateCheckin.getValue() == null ||
                txtCheckinTime.getText().isEmpty() ||
                dateCheckout.getValue() == null ||
                txtCheckOutTime.getText().isEmpty() ||
                comboxPayment.getValue() == null ||
                txtPayment.getText().isEmpty()) {

            new Alert(Alert.AlertType.ERROR, "Please fill all required fields").show();
            return false;
        }

        try {
            Double.parseDouble(txtPayment.getText());
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid payment amount").show();
            return false;
        }

        if (dateCheckin.getValue().isAfter(dateCheckout.getValue())) {
            new Alert(Alert.AlertType.ERROR, "Checkin date cannot be after checkout date").show();
            return false;
        }

        return true;
    }
}