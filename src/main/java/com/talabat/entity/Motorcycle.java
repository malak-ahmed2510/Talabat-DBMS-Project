package com.talabat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MOTORCYCLE")
public class Motorcycle extends Vehicle {
    
    @Column(name = "Motorcycle_license", nullable = false, unique = true, length = 50)
    private String Motocycle_license;
    
    @Column(name = "Driving_License", nullable = false, length = 50)
    private String Driving_License;
    
    @Column(name = "Motorcycle_Plate", nullable = false, unique = true, length = 50)
    private String Motorcycle_Plate;
    
    
    public Motorcycle() {
    }

    public Motorcycle(Rider rider, String motorcycleLicense, String drivingLicense, String motorcyclePlate) {
        super(rider);
        this.Motocycle_license = motorcycleLicense;
        this.Driving_License = drivingLicense;
        this.Motorcycle_Plate = motorcyclePlate;
    }

    public void setMotocycle_license(String Motocycle_license) {
        this.Motocycle_license = Motocycle_license;
    }
    
    public String getMotocycle_license() {
        return Motocycle_license;
    }

    public void setDriving_License(String Driving_License) {
        this.Driving_License = Driving_License;
    }
    
    public String getDriving_License() {
        return Driving_License;
    }

    public void setMotorcycle_Plate(String Motorcycle_Plate) {
        this.Motorcycle_Plate = Motorcycle_Plate;
    }
    
    public String getMotorcycle_Plate() {
        return Motorcycle_Plate;
    }
    
}
