package com.example.Task10.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class ServiceRecord {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int serviceId;
    private String ownerName;
    private String vehicleNumber;
    private String vehicleModel;
    private String serviceType;
    private double serviceCost;
    private LocalDate serviceDate;
    private String serviceStatus;

    public int getServiceId() {
        return serviceId;
    }
    public void setServiceId(int serviceId) {
        this.serviceId=serviceId;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public void setOwnerName(String ownerName) {
        this.ownerName=ownerName;
    }
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber=vehicleNumber;
    }
    public String getVehicleModel() {
        return vehicleModel;
    }
    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel=vehicleModel;
    }
    public String getServiceType() {
        return serviceType;
    }
    public void setServiceType(String serviceType) {
        this.serviceType=serviceType;
    }
    public double getServiceCost() {
        return serviceCost;
    }
    public void setServiceCost(double serviceCost) {
        this.serviceCost=serviceCost;
    }
    public LocalDate getServiceDate() {
        return serviceDate;
    }
    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate=serviceDate;
    }
    public String getServiceStatus() {
        return serviceStatus;
    }
    public void setServiceStatus(String serviceStatus) {
        this.serviceStatus=serviceStatus;
    }
}