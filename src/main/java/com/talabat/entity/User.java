package com.talabat.entity;

import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.*;
import java.util.ArrayList;

@Entity
@Table(name = "USERS")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "User_ID")
    private Long User_ID;
    
    @Column(name = "First_Name", nullable = false, length = 60)
    private String First_Name;
    
    @Column(name = "Last_Name", nullable = false, length = 60)
    private String Last_Name;
     
    @Column(name = "Date_Of_Birth") 
    private LocalDate Date_Of_Birth;
    
    @Column(name = "Gender", length = 10)
    private String Gender;
    
    @Column(name = "Phone_Number", nullable = false, length = 11)
    private String Phone_Number;
     
    @Column(name = "Email", nullable = false, unique = true, length = 100)
    private String Email;
     
    @Column(name = "Points")
    private double Points = 0;
     
    @Column(name="Preferred_Payment_Method", length = 60)
    private String Preferred_Payment_Method;
     
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserAddress> addresses = new ArrayList<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders = new ArrayList<>();
    
    
    public User() {
    }

    public User(String firstName, String lastName, String gender, double points,
            String preferredPaymentMethod, String phoneNumber, String email, LocalDate dateOfBirth) {
        this.First_Name = firstName;
        this.Last_Name = lastName;
        this.Gender = gender;
        this.Points = points;
        this.Preferred_Payment_Method = preferredPaymentMethod;
        this.Phone_Number = phoneNumber;
        this.Email = email;
        this.Date_Of_Birth = dateOfBirth;
    }
    
    public Long getUser_ID() {
        return User_ID;
    }
    
    public void setUserId(long userId) { 
        this.User_ID = userId; 
    }

    public String getFirst_Name() {
        return First_Name;
    }
    
    public void setFirst_Name(String First_Name) {
        this.First_Name = First_Name;
    }


    public String getLast_Name() {
        return Last_Name;
    }
    
    public void setLast_Name(String Last_Name) {
        this.Last_Name = Last_Name;
    }

    public String getGender() {
        return Gender;
    }
    
    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    public double getPoints() {
        return Points;
    }
    
    public void setPoints(double Points) {
        this.Points = Points;
    }

    public String getPreferred_Payment_Method() {
        return Preferred_Payment_Method;
    }
    
    public void setPreferred_Payment_Method(String Preferred_Payment_Method) {
        this.Preferred_Payment_Method = Preferred_Payment_Method;
    }

    public String getPhone_Number() {
        return Phone_Number;
    }
    
    public void setPhone_Number(String Phone_Number) {
        this.Phone_Number = Phone_Number;
    }

    public String getEmail() {
        return Email;
    }
    
    public void setEmail(String Email) {
        this.Email = Email;
    }

    public LocalDate getDate_Of_Birth() {
        return Date_Of_Birth;
    }
    
    public void setDate_Of_Birth(LocalDate Date_Of_Birth) {
        this.Date_Of_Birth = Date_Of_Birth;
    }

    public List<UserAddress> getAddresses() {
        return addresses;
    }
    
    public void setAddresses(List<UserAddress> addresses) {
        this.addresses = addresses;
    }
    
    public List<Order> getOrders() { 
        return orders; 
    }
    
    public void setOrders(List<Order> orders) { 
        this.orders = orders; 
    }
}
