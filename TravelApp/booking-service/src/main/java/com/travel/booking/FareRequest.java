package com.travel.booking;

public class FareRequest {

    private String cabType;
    private double distance;

    public FareRequest() {
    }

    public FareRequest(String cabType, double distance) {
        this.cabType = cabType;
        this.distance = distance;
    }

    public String getCabType() {
        return cabType;
    }

    public void setCabType(String cabType) {
        this.cabType = cabType;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
}
