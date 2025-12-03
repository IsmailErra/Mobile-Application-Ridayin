package com.ridayin.costumerental;

public class Reservation {
    private String costumeName;
    private String clientName;
    private String startDate;
    private String endDate;
    private String status;

    public Reservation(String costumeName, String clientName, String startDate, String endDate, String status) {
        this.costumeName = costumeName;
        this.clientName = clientName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public String getCostumeName() {
        return costumeName;
    }

    public String getClientName() {
        return clientName;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getStatus() {
        return status;
    }
}