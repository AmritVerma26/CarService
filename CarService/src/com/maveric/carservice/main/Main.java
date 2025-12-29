package com.maveric.carservice.main;

import com.maveric.carservice.pojos.*;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Spareparts[] partsArray = {
                new Spareparts("Oil Filter", 500),
                new Spareparts("Air Filter", 300),
                new Spareparts("Brake Pad", 1200)
        };

        Service service = new Service(
                "14/04/2025",
                "Full service",
                Arrays.asList(partsArray),
                1500 // labour cost
        );

        Vehicle vehicle = new Vehicle("Hyundai i20", "TN09AB1234", Arrays.asList(service));

        Customer customer = new Customer("Prakash", "1234567890", vehicle);

        Invoice invoice = new Invoice(customer, vehicle, service);
        Customer c1=new Customer("abc","1h2h3",new Vehicle("1234","axvhjwv",Arrays.asList(service)));

        invoice.printInvoice();
    }
}