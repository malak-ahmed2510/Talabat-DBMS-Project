package com.talabat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "BIKE")
public class Bike extends Vehicle {
    public Bike() {
    }

    public Bike(Rider rider) {
        super(rider);
    }
}
