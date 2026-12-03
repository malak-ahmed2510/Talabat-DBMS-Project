package com.talabat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "USER_ADDRESS")
@IdClass(UserAddressId.class)
public class UserAddress {
    @Id
    @ManyToOne
    @JoinColumn(name = "User_Id", nullable = false)
    private User user;
    
    @Id
    @Column(name = "City", nullable = false, length = 40)
    private String City;
   
    @Id
    @Column(name = "Street", nullable = false, length = 100)
    private String Street;
   
    @Id
    @Column(name = "Building_Number", nullable = false, length = 100)
    private String Building_Number;
   
    @Id
    @Column(name = "Apartment_Number", nullable = false)
    private int Apartment_Number;
   
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }

    public String getCity() {
        return City;
    }
    
    public void setCity(String City) {
        this.City = City;
    }

    public String getStreet() {
        return Street;
    }
    
    public void setStreet(String Street) {
        this.Street = Street;
    }

    public String getBuilding_Number() {
        return Building_Number;
    }
    
    public void setBuilding_Number(String Building_Number) {
        this.Building_Number = Building_Number;
    }

    public int getApartment_Number() {
        return Apartment_Number;
    }

    public void setApartment_Number(int Apartment_Number) {
        this.Apartment_Number = Apartment_Number;
    }
    
}
