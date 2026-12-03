package com.talabat.entity;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vehicle_seq")
    @SequenceGenerator(name = "vehicle_seq", sequenceName = "vehicle_seq", allocationSize = 1)
    @Column(name = "vehicle_id")
    private Integer vehicleId;

    @ManyToOne
    @JoinColumn(name = "rider_id", nullable = false)
    private Rider rider;

    public Vehicle() {
    }

    public Vehicle(Rider rider) {
        this.rider = rider;
    }

    public Integer getVehicleId() {
        return vehicleId; 
    }
    
    public void setVehicleId(Integer vehicleId) {
        this.vehicleId = vehicleId; 
    }

    public Rider getRider() {
        return rider; 
    }
    
    public void setRider(Rider rider) {
        this.rider = rider; 
    }
}
