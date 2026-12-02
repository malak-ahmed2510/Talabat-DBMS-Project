package com.talabat.entity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "riders")
public class Rider {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long Rider_ID;
    
    @Column(nullable = false , length = 50)
     private String First_Name;
    
    @Column(nullable = false , length = 50)
     private String Middle_Name;
    
    @Column(nullable = false , length = 50)
     private String Last_Name;
    
    @Column(nullable = false ,length = 20)
     private String Gender;
    
    @Column(nullable = false, unique = true, length = 20)
     private String National_ID;
   
    @Column(nullable = false,unique = true, length = 11)
     private String Phone_Number;
   
    @Column(nullable = false)
     private LocalDate Date_Of_Birth;
     
     @OneToMany(mappedBy = "rider",
             cascade = CascadeType.ALL,
             orphanRemoval = true)
             
     private List<RiderAddress> addresses = new ArrayList<>();
     

    public void setFirst_Name(String First_Name) {
        this.First_Name = First_Name;
    }

    public void setMiddle_Name(String Middle_Name) {
        this.Middle_Name = Middle_Name;
    }

    public void setLast_Name(String Last_Name) {
        this.Last_Name = Last_Name;
    }

    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    public void setNational_ID(String National_ID) {
        this.National_ID = National_ID;
    }
    
   
   

    public void setPhone_Number(String Phone_Number) {
        this.Phone_Number = Phone_Number;
    }

   

    public void setDate_Of_Birth(LocalDate Date_Of_Birth) {
        this.Date_Of_Birth = Date_Of_Birth;
    }
    
    public void setAddresses(List<RiderAddress> addresses) {
    this.addresses = addresses;
}

 
    public List<RiderAddress> getAddresses() {
    return addresses;
}
    public Long getRider_ID() {
        return Rider_ID;
    }

    public String getFirst_Name() {
        return First_Name;
    }

    public String getMiddle_Name() {
        return Middle_Name;
    }

    public String getLast_Name() {
        return Last_Name;
    }

    public String getGender() {
        return Gender;
    }

    public String getNational_ID() {
        return National_ID;
    }

   

    public String getPhone_Number() {
        return Phone_Number;
    }

   

    public LocalDate getDate_Of_Birth() {
        return Date_Of_Birth;
    }
     
}
