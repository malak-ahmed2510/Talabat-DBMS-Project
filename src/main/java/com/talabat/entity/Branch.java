package com.talabat.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "BRANCH")
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Branch_ID")
    private Long Branch_ID; 
    
    @ManyToOne
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;
    
    @Column(name = "Phone_Number", nullable = false, length = 11)
    private String Phone_Number;
    
    @Column(name = "Delivery_Fee", nullable = false)
    private BigDecimal Delivery_Fee;
    
    @Column(name = "Delivery_Time")
    private int Delivery_Time;
    
    @Column(name = "City", nullable = false, length = 50)
    private String City;
    
    @Column(name = "Street", nullable = false, length = 50)
    private String Street;
    
    @Column(name = "Building_Number", length = 50)
    private String Building_Number;
    
    @Column(name = "Start_Hour")
    private LocalTime Start_Hour;
    
    @Column(name = "End_Hour")
    private LocalTime End_Hour;
    
    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders = new ArrayList<>();

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Stock> stocks = new ArrayList<>();
    
    public Branch() {
    }

    public Branch(Store store, String phoneNumber, LocalTime startHour, LocalTime endHour,
                  BigDecimal deliveryFee, Integer deliveryTime, String city, String street, String buildingNumber) {
        this.store = store;
        this.Phone_Number = phoneNumber;
        this.Start_Hour = startHour;
        this.End_Hour = endHour;
        this.Delivery_Fee = deliveryFee;
        this.Delivery_Time = deliveryTime;
        this.City = city;
        this.Street = street;
        this.Building_Number = buildingNumber;
    }

    public void setBranch_ID(long Branch_ID) {
        this.Branch_ID = Branch_ID;
    }
    
    public Long getBranch_ID() {
        return Branch_ID;
    }
    
    public void setStart_Hour(LocalTime Start_Hour) {
        this.Start_Hour = Start_Hour;
    }
    
    public LocalTime getStart_Hour() {
        return Start_Hour;
    }

    public void setEnd_Hour(LocalTime End_Hour) {
        this.End_Hour = End_Hour;
    }
    
    public LocalTime getEnd_Hour() {
        return End_Hour;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public Store getStore() {
        return store;
    }

    public void setPhone_Number(String Phone_Number) {
        this.Phone_Number = Phone_Number;
    }
    
    public String getPhone_Number() {
        return Phone_Number;
    }

    public void setDelivery_Fee(BigDecimal Delivery_Fee) {
        this.Delivery_Fee = Delivery_Fee;
    }

    public BigDecimal getDelivery_Fee() {
        return Delivery_Fee;
    }
    
    public void setDelivery_Time(int Delivery_Time) {
        this.Delivery_Time = Delivery_Time;
    }
    
    public int getDelivery_Time() {
        return Delivery_Time;
    }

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

    public void setBuilding_Number(String Building_Number) {
        this.Building_Number = Building_Number;
    }
    
    public String getBuilding_Number() {
        return Building_Number;
    }
    
    public List<Order> getOrders() { 
        return orders;
    }
    
    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public List<Stock> getStocks() {
        return stocks;
    }
    
    public void setStocks(List<Stock> stocks) {
        this.stocks = stocks;
    }

}
