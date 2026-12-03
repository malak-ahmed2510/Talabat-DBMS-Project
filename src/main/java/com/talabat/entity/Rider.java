package com.talabat.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "RIDERS")
public class Rider {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Rider_ID")
    private Long Rider_ID;
    
    @Column(name = "First_Name", nullable = false, length = 50)
    private String First_Name;
    
    @Column(name = "Middle_Name", nullable = false, length = 50)
    private String Middle_Name;
    
    @Column(name = "Last_Name", nullable = false, length = 50)
    private String Last_Name;
    
    @Column(name = "Gender", length = 20)
    private String Gender;
    
    @Column(name = "National_ID", nullable = false, unique = true, length = 20)
    private String National_ID;
   
    @Column(name = "Phone_Number", nullable = false, unique = true, length = 11)
    private String Phone_Number;
   
    @Column(name = "Date_Of_Birth")
    private LocalDate Date_Of_Birth;
     
    
    @OneToMany(mappedBy = "rider", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RiderAddress> addresses = new ArrayList<>();
    
    @OneToMany(mappedBy = "rider", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bike> bikes = new ArrayList<>();

    @OneToMany(mappedBy = "rider", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Motorcycle> motorcycles = new ArrayList<>();

    @OneToMany(mappedBy = "rider")
    private List<Order> orders = new ArrayList<>();
    
    
    public Rider() {
    }

    public Rider(String firstName, String middleName, String lastName, String gender,
                 String nationalId, String phoneNumber, LocalDate dateOfBirth) {
        this.First_Name = firstName;
        this.Middle_Name = middleName;
        this.Last_Name = lastName;
        this.Gender = gender;
        this.National_ID = nationalId;
        this.Phone_Number = phoneNumber;
        this.Date_Of_Birth = dateOfBirth;
    }
    
    public void setRiderId(long riderId) {
        this.Rider_ID = riderId; 
    }
    
    public Long getRider_ID() {
        return Rider_ID;
    }
    
    public void setFirst_Name(String First_Name) {
        this.First_Name = First_Name;
    }
    
    public String getFirst_Name() {
        return First_Name;
    }

    public void setMiddle_Name(String Middle_Name) {
        this.Middle_Name = Middle_Name;
    }
    
    public String getMiddle_Name() {
        return Middle_Name;
    }

    public void setLast_Name(String Last_Name) {
        this.Last_Name = Last_Name;
    }
    
    public String getLast_Name() {
        return Last_Name;
    }

    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    public String getGender() {
        return Gender;
    }
    
    public void setNational_ID(String National_ID) {
        this.National_ID = National_ID;
    }

    public String getNational_ID() {
        return National_ID;
    }
    
    public void setPhone_Number(String Phone_Number) {
        this.Phone_Number = Phone_Number;
    }
    
    public String getPhone_Number() {
        return Phone_Number;
    }

    public void setDate_Of_Birth(LocalDate Date_Of_Birth) {
        this.Date_Of_Birth = Date_Of_Birth;
    }
    
    public LocalDate getDate_Of_Birth() {
        return Date_Of_Birth;
    }
    
    public void setAddresses(List<RiderAddress> addresses) {
        this.addresses = addresses;
    }
 
    public List<RiderAddress> getAddresses() {
        return addresses;
    }
    
    public List<Bike> getBikes() { 
        return bikes; 
    }
    
    public void setBikes(List<Bike> bikes) {
        this.bikes = bikes; 
    }

    public List<Motorcycle> getMotorcycles() {
        return motorcycles; 
    }
    
    public void setMotorcycles(List<Motorcycle> motorcycles) {
        this.motorcycles = motorcycles; 
    }
    
    public List<Order> getOrders() {
        return orders; 
    }
    
    public void setOrders(List<Order> orders) {
        this.orders = orders; 
    }
     
}
