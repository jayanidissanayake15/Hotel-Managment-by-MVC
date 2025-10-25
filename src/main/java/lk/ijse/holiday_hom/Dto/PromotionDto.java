package lk.ijse.holiday_hom.Dto;

import java.time.LocalDate;

public class PromotionDto {
    private String promotionId;
    private String promotionName;
    private double discountRate;
    private LocalDate validityPeriod;
    private String bookingId;
    private String visitorId;
    private LocalDate dateCreated;

    public PromotionDto() {
    }

    public PromotionDto(String promotionId, String promotionName, double discountRate, LocalDate validityPeriod, String bookingId, String visitorId, LocalDate dateCreated) {
        this.promotionId = promotionId;
        this.promotionName = promotionName;
        this.discountRate = discountRate;
        this.validityPeriod = validityPeriod;
        this.bookingId = bookingId;
        this.visitorId = visitorId;
        this.dateCreated = dateCreated;
    }

    // Getters and Setters
    public String getPromotionId() {
        return promotionId;
    }

    public void setPromotionId(String promotionId) {
        this.promotionId = promotionId;
    }

    public String getPromotionName() {
        return promotionName;
    }

    public void setPromotionName(String promotionName) {
        this.promotionName = promotionName;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public LocalDate getValidityPeriod() {
        return validityPeriod;
    }

    public void setValidityPeriod(LocalDate validityPeriod) {
        this.validityPeriod = validityPeriod;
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

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDate dateCreated) {
        this.dateCreated = dateCreated;
    }

    @Override
    public String toString() {
        return "PromotionDto{" +
                "promotionId='" + promotionId + '\'' +
                ", promotionName='" + promotionName + '\'' +
                ", discountRate=" + discountRate +
                ", validityPeriod=" + validityPeriod +
                ", bookingId='" + bookingId + '\'' +
                ", visitorId='" + visitorId + '\'' +
                ", dateCreated=" + dateCreated +
                '}';
    }
}