package com.travel.fare;

import org.springframework.stereotype.Service;

@Service
public class FareService {

    public double calculateFare(String cabType, double distance) {
        double baseFare;
        double perKm;

        switch (cabType.toUpperCase()) {
            case "MINI":
                baseFare = 50;
                perKm = 10;
                break;
            case "SEDAN":
                baseFare = 80;
                perKm = 15;
                break;
            case "SUV":
                baseFare = 100;
                perKm = 20;
                break;
            default:
                throw new IllegalArgumentException("Unknown cab type: " + cabType);
        }

        return baseFare + (distance * perKm);
    }
}
