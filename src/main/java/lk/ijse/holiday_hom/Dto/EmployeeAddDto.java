package lk.ijse.holiday_hom.Dto;

import java.time.LocalDate;

public class EmployeeAddDto {
    private String empId;
    private String name;
    private String nic;
    private String email;
    private String jobRole;
    private String contact;
    private String gender;
    private String address;
    private LocalDate createdAt;

    public EmployeeAddDto() {
    }

    public EmployeeAddDto(String empId, String name, String nic, String email, String jobRole,
                          String contact, String gender, String address, LocalDate createdAt) {
        this.empId = empId;
        this.name = name;
        this.nic = nic;
        this.email = email;
        this.jobRole = jobRole;
        this.contact = contact;
        this.gender = gender;
        this.address = address;
        this.createdAt = createdAt;
    }

    // Getters
    public String getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public String getNic() {
        return nic;
    }

    public String getEmail() {
        return email;
    }

    public String getJobRole() {
        return jobRole;
    }

    public String getContact() {
        return contact;
    }

    public String getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "EmployeeAddDto{" +
                "empId='" + empId + '\'' +
                ", name='" + name + '\'' +
                ", nic='" + nic + '\'' +
                ", email='" + email + '\'' +
                ", jobRole='" + jobRole + '\'' +
                ", contact='" + contact + '\'' +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}