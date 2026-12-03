package com.talabat.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "RIDER_ADDRESS")
@IdClass(RiderAddressId.class)
public class RiderAddress {
    @Id
    @ManyToOne
    @JoinColumn(name = "Rider_ID", nullable = false)
    private Rider rider;
 
    
    @Id
    @Column(name = "City", nullable = false, length = 40)
    private String City;
    
    @Id
    @Column(name = "Street", nullable = false, length = 100)
    private String Street;
    
    @Id
    @Column(name = "Building_Number", nullable = false, length = 100)
    private int Building_Number;
    
    
    public void setCity(String City) {
        this.City = City;
    }
    
    public String getCity() {
        return City;
    }

    public void setStreet(String Street) {
        this.Street = Street;
    }
    
    public String getStreet() {
        return Street;
    }

    public void setBuilding_Number(int Building_Number) {
        this.Building_Number = Building_Number;
    }
    
    public int getBuilding_Number() {
        return Building_Number;
    }
    
    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public Rider getRider() {
        return rider;
    }

}
