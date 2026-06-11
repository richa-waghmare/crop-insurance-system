package com.pmfby.model;

import java.time.LocalDateTime;

/**
 * Farmer model class
 */
public class Farmer {
    private int farmerId;
    private String name;
    private String aadharNumber;
    private String phoneNumber;
    private String email;
    private String village;
    private String district;
    private String state;
    private String bankAccount;
    private String ifscCode;
    private LocalDateTime createdDate;
    private String status;

    // Constructors
    public Farmer() {
    }

    public Farmer(int farmerId, String name, String aadharNumber, String phoneNumber) {
        this.farmerId = farmerId;
        this.name = name;
        this.aadharNumber = aadharNumber;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public int getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Farmer{" +
                "farmerId=" + farmerId +
                ", name='" + name + '\'' +
                ", aadharNumber='" + aadharNumber + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", village='" + village + '\'' +
                ", district='" + district + '\'' +
                '}';
    }
}
