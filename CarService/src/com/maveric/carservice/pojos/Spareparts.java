package com.maveric.carservice.pojos;

public class Spareparts {
    private String partName;
    private double price;

    public Spareparts(String partName, double price) {
        this.partName = partName;
        this.price = price;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
