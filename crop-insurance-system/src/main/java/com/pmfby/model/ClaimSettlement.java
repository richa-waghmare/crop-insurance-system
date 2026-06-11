package com.pmfby.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ClaimSettlement model class
 */
public class ClaimSettlement {
    private int settlementId;
    private int claimId;
    private int farmerId;
    private int assessmentId;
    private BigDecimal settlementAmount;
    private LocalDate approvedDate;
    private LocalDate paymentDate;
    private String paymentMethod;
    private String settlementRemarks;
    private String settlementStatus;
    private LocalDate createdDate;

    // Constructors
    public ClaimSettlement() {
    }

    public ClaimSettlement(int claimId, int farmerId, int assessmentId, BigDecimal amount) {
        this.claimId = claimId;
        this.farmerId = farmerId;
        this.assessmentId = assessmentId;
        this.settlementAmount = amount;
    }

    // Getters and Setters
    public int getSettlementId() {
        return settlementId;
    }

    public void setSettlementId(int settlementId) {
        this.settlementId = settlementId;
    }

    public int getClaimId() {
        return claimId;
    }

    public void setClaimId(int claimId) {
        this.claimId = claimId;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public int getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(int assessmentId) {
        this.assessmentId = assessmentId;
    }

    public BigDecimal getSettlementAmount() {
        return settlementAmount;
    }

    public void setSettlementAmount(BigDecimal settlementAmount) {
        this.settlementAmount = settlementAmount;
    }

    public LocalDate getApprovedDate() {
        return approvedDate;
    }

    public void setApprovedDate(LocalDate approvedDate) {
        this.approvedDate = approvedDate;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getSettlementRemarks() {
        return settlementRemarks;
    }

    public void setSettlementRemarks(String settlementRemarks) {
        this.settlementRemarks = settlementRemarks;
    }

    public String getSettlementStatus() {
        return settlementStatus;
    }

    public void setSettlementStatus(String settlementStatus) {
        this.settlementStatus = settlementStatus;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "ClaimSettlement{" +
                "settlementId=" + settlementId +
                ", claimId=" + claimId +
                ", settlementAmount=" + settlementAmount +
                ", settlementStatus='" + settlementStatus + '\'' +
                '}';
    }
}
