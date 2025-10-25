package lk.ijse.holiday_hom.Dto;

import java.time.LocalDate;

public class BookingDto {
    private String bookingId;
    private String visitorId;
    private LocalDate bookingDate;
    private String bookingStatus;
    private String roomNumber;
    private int memberCount;
    private String promotionId;
    private LocalDate checkinDate;
    private String checkinTime;
    private LocalDate checkoutDate;
    private String checkoutTime;
    private String paymentStatus;
    private double paymentAmount;

    // Constructors
    public BookingDto() {}

    public BookingDto(String bookingId, String visitorId, LocalDate bookingDate, String bookingStatus,
                      String roomNumber, int memberCount, String promotionId, LocalDate checkinDate,
                      String checkinTime, LocalDate checkoutDate, String checkoutTime,
                      String paymentStatus, double paymentAmount) {
        this.bookingId = bookingId;
        this.visitorId = visitorId;
        this.bookingDate = bookingDate;
        this.bookingStatus = bookingStatus;
        this.roomNumber = roomNumber;
        this.memberCount = memberCount;
        this.promotionId = promotionId;
        this.checkinDate = checkinDate;
        this.checkinTime = checkinTime;
        this.checkoutDate = checkoutDate;
        this.checkoutTime = checkoutTime;
        this.paymentStatus = paymentStatus;
        this.paymentAmount = paymentAmount;
    }

    // Getters and Setters
    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
    public String getVisitorId() { return visitorId; }
    public void setVisitorId(String visitorId) { this.visitorId = visitorId; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public int getMemberCount() { return memberCount; }
    public void setMemberCount(int memberCount) { this.memberCount = memberCount; }
    public String getPromotionId() { return promotionId; }
    public void setPromotionId(String promotionId) { this.promotionId = promotionId; }
    public LocalDate getCheckinDate() { return checkinDate; }
    public void setCheckinDate(LocalDate checkinDate) { this.checkinDate = checkinDate; }
    public String getCheckinTime() { return checkinTime; }
    public void setCheckinTime(String checkinTime) { this.checkinTime = checkinTime; }
    public LocalDate getCheckoutDate() { return checkoutDate; }
    public void setCheckoutDate(LocalDate checkoutDate) { this.checkoutDate = checkoutDate; }
    public String getCheckoutTime() { return checkoutTime; }
    public void setCheckoutTime(String checkoutTime) { this.checkoutTime = checkoutTime; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public double getPaymentAmount() { return paymentAmount; }
    public void setPaymentAmount(double paymentAmount) { this.paymentAmount = paymentAmount; }
}