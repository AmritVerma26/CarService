package com.maveric.carservice.pojos;

import java.util.List;

public class Vehicle {

    private String model;
    private String registrationNumber;
    private List<Service> serviceHistory;

    public Vehicle(String model, String registrationNumber, List<Service> serviceHistory) {
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.serviceHistory = serviceHistory;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public List<Service> getServiceHistory() {
        return serviceHistory;
    }

    public void setServiceHistory(List<Service> serviceHistory) {
        this.serviceHistory = serviceHistory;
    }
}

