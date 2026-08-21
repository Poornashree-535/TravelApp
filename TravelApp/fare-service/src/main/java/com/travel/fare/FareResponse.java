package com.travel.fare;

public class FareResponse {

    private double fare;

    public FareResponse() {
    }

    public FareResponse(double fare) {
        this.fare = fare;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }
}
