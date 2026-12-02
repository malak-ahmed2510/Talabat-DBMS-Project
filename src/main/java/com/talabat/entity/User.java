package com.talabat.entity;
import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.*;
import java.util.ArrayList;

@Entity
@Table(name = "users")
public class User {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long User_ID;
    
    @Column(nullable = false , length = 60)
     private String First_Name;
    @Column(nullable = false , length = 60)
     private String Last_Name;
     
     @Column(length = 10)
     private String Gender;
     
     @Column(nullable = false)
     private Integer Points = 0;
     
     @Column(length = 40)
     private String Preferred_Payment_Method;
     
     @Column(nullable = false, unique = true, length = 11)
     private String Phone_Number;
     
     @Column(nullable = false, unique = true, length = 100)
     private String Email;
     
     
     private LocalDate Date_Of_Birth;
     
     @OneToMany(mappedBy = "user" ,
             cascade = CascadeType.ALL,
             orphanRemoval = true)
     
     private List<UserAddress> addresses = new ArrayList<>();

    public Long getUser_ID() {
        return User_ID;
    }

    public String getFirst_Name() {
        return First_Name;
    }

    public String getLast_Name() {
        return Last_Name;
    }

    public String getGender() {
        return Gender;
    }

    public Integer getPoints() {
        return Points;
    }

    public String getPreferred_Payment_Method() {
        return Preferred_Payment_Method;
    }

    public String getPhone_Number() {
        return Phone_Number;
    }

    public String getEmail() {
        return Email;
    }

    public LocalDate getDate_Of_Birth() {
        return Date_Of_Birth;
    }

    public List<UserAddress> getAddresses() {
        return addresses;
    }

    public void setFirst_Name(String First_Name) {
        this.First_Name = First_Name;
    }

    public void setLast_Name(String Last_Name) {
        this.Last_Name = Last_Name;
    }

    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    public void setPoints(Integer Points) {
        this.Points = Points;
    }

    public void setPreferred_Payment_Method(String Preferred_Payment_Method) {
        this.Preferred_Payment_Method = Preferred_Payment_Method;
    }

    public void setPhone_Number(String Phone_Number) {
        this.Phone_Number = Phone_Number;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public void setDate_Of_Birth(LocalDate Date_Of_Birth) {
        this.Date_Of_Birth = Date_Of_Birth;
    }

    public void setAddresses(List<UserAddress> addresses) {
        this.addresses = addresses;
    }
     
    
}
