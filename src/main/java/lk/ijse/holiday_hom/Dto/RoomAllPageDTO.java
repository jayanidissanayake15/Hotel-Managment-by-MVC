package lk.ijse.holiday_hom.Dto;

import javafx.beans.property.*;

import java.time.LocalDateTime;

public class RoomAllPageDTO {
    private final StringProperty roomNumber;
    private final StringProperty roomType;
    private final StringProperty facility;
    private final IntegerProperty maxOccupancy;
    private final DoubleProperty roomRate;
    private final StringProperty roomStatus;
    private final StringProperty roomAddDate;

    public RoomAllPageDTO(String roomNumber, String roomType, String facility,
                          int maxOccupancy, double roomRate, String roomStatus,
                          LocalDateTime roomAddDate) {
        this.roomNumber = new SimpleStringProperty(roomNumber);
        this.roomType = new SimpleStringProperty(roomType);
        this.facility = new SimpleStringProperty(facility);
        this.maxOccupancy = new SimpleIntegerProperty(maxOccupancy);
        this.roomRate = new SimpleDoubleProperty(roomRate);
        this.roomStatus = new SimpleStringProperty(roomStatus);
        this.roomAddDate = new SimpleStringProperty(roomAddDate != null ? roomAddDate.toString() : "");
    }

    // Property getters
    public StringProperty roomNumberProperty() { return roomNumber; }
    public StringProperty roomTypeProperty() { return roomType; }
    public StringProperty facilityProperty() { return facility; }
    public IntegerProperty maxOccupancyProperty() { return maxOccupancy; }
    public DoubleProperty roomRateProperty() { return roomRate; }
    public StringProperty roomStatusProperty() { return roomStatus; }
    public StringProperty roomAddDateProperty() { return roomAddDate; }

    // Regular getters
    public String getRoomNumber() { return roomNumber.get(); }
    public String getRoomType() { return roomType.get(); }
    public String getFacility() { return facility.get(); }
    public int getMaxOccupancy() { return maxOccupancy.get(); }
    public double getRoomRate() { return roomRate.get(); }
    public String getRoomStatus() { return roomStatus.get(); }
    public String getRoomAddDate() { return roomAddDate.get(); }

    // Setters
    public void setRoomNumber(String roomNumber) { this.roomNumber.set(roomNumber); }
    public void setRoomType(String roomType) { this.roomType.set(roomType); }
    public void setFacility(String facility) { this.facility.set(facility); }
    public void setMaxOccupancy(int maxOccupancy) { this.maxOccupancy.set(maxOccupancy); }
    public void setRoomRate(double roomRate) { this.roomRate.set(roomRate); }
    public void setRoomStatus(String roomStatus) { this.roomStatus.set(roomStatus); }
    public void setRoomAddDate(LocalDateTime roomAddDate) {
        this.roomAddDate.set(roomAddDate != null ? roomAddDate.toString() : "");
    }
}