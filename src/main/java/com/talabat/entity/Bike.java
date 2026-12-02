package com.talabat.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "Bike")
public class Bike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Vehicle_Id;
    
    @OneToOne
    @JoinColumn(name = "Rider_Id", referencedColumnName = "Rider_Id", unique = true, nullable = false)
    private Rider rider;

    @OneToMany
    @JoinColumn(name = "Rider_Id", referencedColumnName = "Rider_Id", unique = true, nullable = false)
    private Rider rider;

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public Rider getRider() {
        return rider;
    }

    public Long getVehicle_Id() {
        return Vehicle_Id;
    }

}
