package com.talabat.entity;
import jakarta.persistence.*;

import java.math.BigDecimal;
@Entity
@Table(name = "Branch")
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Branch_Id; 
    
    @Column(name = "Phone_Number", nullable = false, length = 11)
    private String Phone_Number;
    
    @Column(name = "Delivery_fee", nullable = false)
    private BigDecimal Delivery_fee;
    
    @Column(name = "Delivery_Time", nullable = false)
    private int Delivery_Time;
    
    @Column(name = "City", nullable = false, length = 50)
    private String City;
    
    @Column(name = "Street", nullable = false, length = 50)
    private String Street;
    
    @Column(name = "Building_Number", nullable = false, length = 50)
    private String Building_Number;
    
    @Column(name = "Start_Hour", nullable = false, length = 50)
    private String Start_Hour;
    
    @Column(name = "End_Hour", nullable = false, length = 50)
    private String End_Hour;
    
    @ManyToOne(fetch = FetchType.LAZY)

    public void setStart_Hour(String Start_Hour) {
        this.Start_Hour = Start_Hour;
    }

    public void setEnd_Hour(String End_Hour) {
        this.End_Hour = End_Hour;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public String getStart_Hour() {
        return Start_Hour;
    }

    public String getEnd_Hour() {
        return End_Hour;
    }

    public Store getStore() {
        return store;
    }
    
    
    @ManyToOne
    @JoinColumn(name = "Store_Id")
    private Store store;

    public void setPhone_Number(String Phone_Number) {
        this.Phone_Number = Phone_Number;
    }

    public void setDelivery_fee(BigDecimal Delivery_fee) {
        this.Delivery_fee = Delivery_fee;
    }

    public void setDelivery_Time(int Delivery_Time) {
        this.Delivery_Time = Delivery_Time;
    }

    public void setCity(String City) {
        this.City = City;
    }

    public void setStreet(String Street) {
        this.Street = Street;
    }

    public void setBuilding_Number(String Building_Number) {
        this.Building_Number = Building_Number;
    }

    public Long getBranch_Id() {
        return Branch_Id;
    }


    public String getPhone_Number() {
        return Phone_Number;
    }

    public BigDecimal getDelivery_fee() {
        return Delivery_fee;
    }

    public int getDelivery_Time() {
        return Delivery_Time;
    }

    public String getCity() {
        return City;
    }

    public String getStreet() {
        return Street;
    }

    public String getBuilding_Number() {
        return Building_Number;
    }
    
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }

}
