package com.pmfby.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * LossAssessment model class
 */
public class LossAssessment {
    private int assessmentId;
    private int claimId;
    private String assessorName;
    private LocalDate assessmentDate;
    private LocalDate visitDate;
    private BigDecimal lossPercentageAssessed;
    private BigDecimal assessmentAmount;
    private String assessmentReport;
    private int photosUploaded;
    private String status;
    private LocalDate createdDate;

    // Constructors
    public LossAssessment() {
    }

    public LossAssessment(int claimId, String assessorName, BigDecimal lossPercentage) {
        this.claimId = claimId;
        this.assessorName = assessorName;
        this.lossPercentageAssessed = lossPercentage;
    }

    // Getters and Setters
    public int getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(int assessmentId) {
        this.assessmentId = assessmentId;
    }

    public int getClaimId() {
        return claimId;
    }

    public void setClaimId(int claimId) {
        this.claimId = claimId;
    }

    public String getAssessorName() {
        return assessorName;
    }

    public void setAssessorName(String assessorName) {
        this.assessorName = assessorName;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public BigDecimal getLossPercentageAssessed() {
        return lossPercentageAssessed;
    }

    public void setLossPercentageAssessed(BigDecimal lossPercentageAssessed) {
        this.lossPercentageAssessed = lossPercentageAssessed;
    }

    public BigDecimal getAssessmentAmount() {
        return assessmentAmount;
    }

    public void setAssessmentAmount(BigDecimal assessmentAmount) {
        this.assessmentAmount = assessmentAmount;
    }

    public String getAssessmentReport() {
        return assessmentReport;
    }

    public void setAssessmentReport(String assessmentReport) {
        this.assessmentReport = assessmentReport;
    }

    public int getPhotosUploaded() {
        return photosUploaded;
    }

    public void setPhotosUploaded(int photosUploaded) {
        this.photosUploaded = photosUploaded;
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
        return "LossAssessment{" +
                "assessmentId=" + assessmentId +
                ", claimId=" + claimId +
                ", assessorName='" + assessorName + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
