package com.maveric.carservice.pojos;

public class Invoice {
    private Customer customer;
    private Vehicle vehicle;
    private Service service;

    public Invoice(Customer customer, Vehicle vehicle, Service service) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.service = service;
    }

    public double calculateTotalServiceCost() {
        double partstotal = 0;
        for (Spareparts part : service.getSparePartsUsed()) {
            partstotal += part.getPrice();
        }
        return partstotal + service.getLabourCost();
    }

    public void printInvoice() {
        System.out.println("Invoice");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Phone: " + customer.getPhone());
        System.out.println("Vehicle: " + vehicle.getModel() + " [" + vehicle.getRegistrationNumber() + "]");
        System.out.println("Service Type: " + service.getServiceType());
        System.out.println("Service Date: " + service.getServiceDate());
        System.out.println("Total Cost: ₹" + calculateTotalServiceCost());
    }
}
