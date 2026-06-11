package com.pmfby.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Claim model class
 */
public class Claim {
    private int claimId;
    private int policyId;
    private int farmerId;
    private String claimNumber;
    private LocalDate claimDate;
    private String lossType;
    private String lossDescription;
    private BigDecimal estimatedLossPercentage;
    private BigDecimal lossAmount;
    private String status;
    private LocalDate createdDate;

    // Constructors
    public Claim() {
    }

    public Claim(int policyId, int farmerId, String claimNumber, LocalDate claimDate) {
        this.policyId = policyId;
        this.farmerId = farmerId;
        this.claimNumber = claimNumber;
        this.claimDate = claimDate;
    }

    // Getters and Setters
    public int getClaimId() {
        return claimId;
    }

    public void setClaimId(int claimId) {
        this.claimId = claimId;
    }

    public int getPolicyId() {
        return policyId;
    }

    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public String getClaimNumber() {
        return claimNumber;
    }

    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }

    public LocalDate getClaimDate() {
        return claimDate;
    }

    public void setClaimDate(LocalDate claimDate) {
        this.claimDate = claimDate;
    }

    public String getLossType() {
        return lossType;
    }

    public void setLossType(String lossType) {
        this.lossType = lossType;
    }

    public String getLossDescription() {
        return lossDescription;
    }

    public void setLossDescription(String lossDescription) {
        this.lossDescription = lossDescription;
    }

    public BigDecimal getEstimatedLossPercentage() {
        return estimatedLossPercentage;
    }

    public void setEstimatedLossPercentage(BigDecimal estimatedLossPercentage) {
        this.estimatedLossPercentage = estimatedLossPercentage;
    }

    public BigDecimal getLossAmount() {
        return lossAmount;
    }

    public void setLossAmount(BigDecimal lossAmount) {
        this.lossAmount = lossAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Claim{" +
                "claimId=" + claimId +
                ", claimNumber='" + claimNumber + '\'' +
                ", farmerId=" + farmerId +
                ", status='" + status + '\'' +
                ", lossType='" + lossType + '\'' +
                '}';
    }
}
