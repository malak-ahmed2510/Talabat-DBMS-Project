package com.talabat.entity;
import jakarta.persistence.*;


@Entity
@Table(name = "user_address")
@IdClass(UserAddressId.class)
public class UserAddress {
    
     @Id
   @Column(nullable = false , length = 40)
    private String City;
   
   @Id
   @Column(nullable = false , length = 100)
   private String Street;
   
   @Id
   private int Building_Number;
   
   @Id
    private int Apartment_Number;
    
    
    @Id
    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;
    
    
    
    public User getUser() {
    return user;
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

    public int getApartment_Number() {
        return Apartment_Number;
    }
    
    public void setUser(User user) {
        this.user = user;
    }

    public void setCity(String City) {
        this.City = City;
    }

    public void setStreet(String Street) {
        this.Street = Street;
    }

    public void setBuilding_Number(int Building_Number) {
        this.Building_Number = Building_Number;
    }

    public void setApartment_Number(int Apartment_Number) {
        this.Apartment_Number = Apartment_Number;
    }
    
   
}
