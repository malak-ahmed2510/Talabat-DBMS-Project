package com.talabat.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "rider_address")
@IdClass(RiderAddressId.class)
public class RiderAddress {
    
     @Id
    @ManyToOne
    @JoinColumn(name = "rider_id", nullable = false)
    private Rider rider;
 
    
    @Id
    @Column(nullable = false, length = 40)
    private String City;
    
    @Id
    @Column(nullable = false, length = 100)
    private String Street;
    
    @Id
    private int Building_Number;
   
    public void setCity(String City) {
        this.City = City;
    }

    public void setStreet(String Street) {
        this.Street = Street;
    }

    public void setBuilding_Number(int Building_Number) {
        this.Building_Number = Building_Number;
    }
    
     public void setRider(Rider rider) {
    this.rider = rider;
}



    public Rider getRider() {
        return rider;
    }

    public String getCity() {
        return City;
    }

    public String getStreet() {
        return Street;
    }

    public int getBuilding_Number() {
        return Building_Number;
    }

}
