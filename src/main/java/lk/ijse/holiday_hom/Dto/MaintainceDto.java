package lk.ijse.holiday_hom.Dto;

import java.sql.Date;
import java.sql.Timestamp;

public class MaintainceDto {
    private int maintenanceId;
    private String type;
    private String status;
    private Date lastMaintainedDate;
    private String employeeName;
    private String roomNumber;
    private String action;
    private Timestamp date;

    public MaintainceDto() {
    }

    public MaintainceDto(int maintenanceId, String type, String status, Date lastMaintainedDate, String employeeName, String roomNumber, String action, Timestamp date) {
        this.maintenanceId = maintenanceId;
        this.type = type;
        this.status = status;
        this.lastMaintainedDate = lastMaintainedDate;
        this.employeeName = employeeName;
        this.roomNumber = roomNumber;
        this.action = action;
        this.date = date;
    }

    // Getters and Setters
    public int getMaintenanceId() {
        return maintenanceId;
    }

    public void setMaintenanceId(int maintenanceId) {
        this.maintenanceId = maintenanceId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getLastMaintainedDate() {
        return lastMaintainedDate;
    }

    public void setLastMaintainedDate(Date lastMaintainedDate) {
        this.lastMaintainedDate = lastMaintainedDate;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Timestamp getDate() {
        return date;
    }

    public void setDate(Timestamp date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "MaintainceDto{" +
                "maintenanceId=" + maintenanceId +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                ", lastMaintainedDate=" + lastMaintainedDate +
                ", employeeName='" + employeeName + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                ", action='" + action + '\'' +
                ", date=" + date +
                '}';
    }
}