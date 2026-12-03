package com.talabat.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "STORE")
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Store_ID")
    private Long Store_Id;
    
    @Column(name = "Name", nullable = false, length = 100)
    private String Store_Name;
    
    @Column(name = "Description")
    private String Store_description;
    
    @Column(name = "Service_Rate", nullable = false)
    private BigDecimal Store_Service_rate;
    
    @Column(name = "Min_Order_Price")
    private BigDecimal Store_Min_order_Price;
    
    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Branch> branches = new ArrayList<>();
    
    @OneToMany(mappedBy = "store")
    private List<Sells> sells = new ArrayList<>();

    public Store() {
    }

    public Store(String name, BigDecimal minimumPrice, String description, BigDecimal serviceRate) {
        this.Store_Name = name;
        this.Store_Min_order_Price = minimumPrice;
        this.Store_description = description;
        this.Store_Service_rate = serviceRate;
    }
    
    public Long getStore_Id() {
        return Store_Id;
    }
    
    public void setStoreId(long storeId) { 
        this.Store_Id = storeId; 
    }
    
    public String getStore_Name() {
        return Store_Name;
    }
    
    public void setStore_Name(String Store_Name) {
        this.Store_Name = Store_Name;
    }

    public String getStore_description() {
        return Store_description;
    }

    public void setStore_description(String Store_description) {
        this.Store_description = Store_description;
    }
    
    public BigDecimal getStore_Service_rate() {
        return Store_Service_rate;
    }
    
    public void setStore_Service_rate(BigDecimal Store_Service_rate) {
        this.Store_Service_rate = Store_Service_rate;
    }

    public BigDecimal getStore_Min_order_Price() {
        return Store_Min_order_Price;
    }

    public void setStore_Min_order_Price(BigDecimal Store_Min_order_Price) {
        this.Store_Min_order_Price = Store_Min_order_Price;
    }
    
    public List<Branch> getBranches() {
        return branches; 
    }
    
    public void addBranch(Branch branch) {
        branches.add(branch);
        branch.setStore(this);
    }
    
    public List<Sells> getSells() {
        return sells; 
    }

    public void addSell(Sells sell) {
        sells.add(sell);
        sell.setStore(this);
    }   
}
