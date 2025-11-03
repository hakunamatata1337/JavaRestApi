package com.example.javarestapi.api.model;

import java.util.Date;

public class Animal {
    private int registrationNo;
    private Date arrivedAt;
    private int weight;
    private String type;
    private String farm;

    public Animal( int registrationNo, Date arrivedAt, int weight,String type, String farm) {
        this.registrationNo = registrationNo;
        this.arrivedAt = arrivedAt;
        this.weight = weight;
        this.type = type;
        this.farm = farm;
    }

    public Animal() {}


    public int getRegistrationNo() {
        return registrationNo;
    }

    public void setRegistrationNo(int registrationNo) {
        this.registrationNo = registrationNo;
    }

    public Date getArrivalAt() {
        return arrivedAt;
    }

    public void setArrivalAt(Date arrivedAt) {
        this.arrivedAt = arrivedAt;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFarm() {
        return farm;
    }

    public void setFarm(String farm) {
        this.farm = farm;
    }
}
