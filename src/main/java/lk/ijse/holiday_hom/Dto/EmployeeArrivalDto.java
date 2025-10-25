package lk.ijse.holiday_hom.Dto;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class EmployeeArrivalDto {
    private final StringProperty employeeId = new SimpleStringProperty();
    private final StringProperty date = new SimpleStringProperty();
    private final StringProperty inTime = new SimpleStringProperty();
    private final StringProperty outTime = new SimpleStringProperty();
    private final StringProperty status = new SimpleStringProperty();

    public EmployeeArrivalDto() {
    }

    public EmployeeArrivalDto(String employeeId, String date, String inTime, String outTime, String status) {
        this.employeeId.set(employeeId);
        this.date.set(date);
        this.inTime.set(inTime);
        this.outTime.set(outTime);
        this.status.set(status);
    }

    // Getters
    public String getEmployeeId() {
        return employeeId.get();
    }

    public String getDate() {
        return date.get();
    }

    public String getInTime() {
        return inTime.get();
    }

    public String getOutTime() {
        return outTime.get();
    }

    public String getStatus() {
        return status.get();
    }

    // Setters
    public void setEmployeeId(String employeeId) {
        this.employeeId.set(employeeId);
    }

    public void setDate(String date) {
        this.date.set(date);
    }

    public void setInTime(String inTime) {
        this.inTime.set(inTime);
    }

    public void setOutTime(String outTime) {
        this.outTime.set(outTime);
    }

    public void setStatus(String status) {
        this.status.set(status);
    }

    // Property getters
    public StringProperty employeeIdProperty() {
        return employeeId;
    }

    public StringProperty dateProperty() {
        return date;
    }

    public StringProperty inTimeProperty() {
        return inTime;
    }

    public StringProperty outTimeProperty() {
        return outTime;
    }

    public StringProperty statusProperty() {
        return status;
    }
}