package lk.ijse.holiday_hom.Dto;

import java.time.LocalDate;

public class InvoiceDto {
    private String invoiceNumber;
    private String bookingId;
    private String visitorId;
    private String serviceId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private String paymentStatus;
    private double totalAmount;

    public InvoiceDto() {
    }

    public InvoiceDto(String invoiceNumber, String bookingId, String visitorId, String serviceId, LocalDate issueDate, LocalDate dueDate, String paymentStatus, double totalAmount) {
        this.invoiceNumber = invoiceNumber;
        this.bookingId = bookingId;
        this.visitorId = visitorId;
        this.serviceId = serviceId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.paymentStatus = paymentStatus;
        this.totalAmount = totalAmount;
    }

    // Getters and Setters
    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(String visitorId) {
        this.visitorId = visitorId;
    }

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "InvoiceDto{" +
                "invoiceNumber='" + invoiceNumber + '\'' +
                ", bookingId='" + bookingId + '\'' +
                ", visitorId='" + visitorId + '\'' +
                ", serviceId='" + serviceId + '\'' +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", totalAmount=" + totalAmount +
                '}';
    }
}