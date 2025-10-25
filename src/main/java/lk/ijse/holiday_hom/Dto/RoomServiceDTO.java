package lk.ijse.holiday_hom.Dto;

import java.sql.Timestamp;

public class RoomServiceDTO {
    private String serviceId;
    private String serviceType;
    private String status;
    private String employeeId;
    private String visitorId;
    private String roomNumber;
    private Timestamp serviceDate;

    public RoomServiceDTO(String serviceId, String serviceType, String status, String employeeId, String visitorId, String roomNumber, Timestamp serviceDate) {
        this.serviceId = serviceId;
        this.serviceType = serviceType;
        this.status = status;
        this.employeeId = employeeId;
        this.visitorId = visitorId;
        this.roomNumber = roomNumber;
        this.serviceDate = serviceDate;
    }

    // Getters and Setters

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(String visitorId) {
        this.visitorId = visitorId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Timestamp getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(Timestamp serviceDate) {
        this.serviceDate = serviceDate;
    }
}
