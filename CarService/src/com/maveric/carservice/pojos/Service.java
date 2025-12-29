package com.maveric.carservice.pojos;

import java.util.List;

public class Service {
    private String serviceDate;
    private String serviceType;
    private List<Spareparts> sparePartsUsed;
    private double labourCost;

    public Service(String serviceDate, String serviceType, List<Spareparts> sparePartsUsed, double labourCost) {
        this.serviceDate = serviceDate;
        this.serviceType = serviceType;
        this.sparePartsUsed = sparePartsUsed;
        this.labourCost = labourCost;
    }

    public String getServiceDate() {
        return serviceDate;
    }

    public String getServiceType() {
        return serviceType;
    }

    public List<Spareparts> getSparePartsUsed() {
        return sparePartsUsed;
    }

    public double getLabourCost() {
        return labourCost;
    }
}
