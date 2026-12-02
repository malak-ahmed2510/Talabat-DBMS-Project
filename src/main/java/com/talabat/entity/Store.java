package com.talabat.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "Store")
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Store_Id;
    @Column(name = "Store_Name", nullable = false)
    private String Store_Name;
    @Column(name = "Store_description", nullable = false)
    private String Store_description;
    @Column(name = "Store_Service_rate", nullable = false)
    private BigDecimal Store_Service_rate;
    @Column(name = "Store_Min_order_Price", nullable = false)
    private BigDecimal Store_Min_order_Price;
    
    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Branch> branches = new ArrayList<>();
    
    @OneToMany(mappedBy = "store")
    private List<Sells> sells = new ArrayList<>();

    public Long getStore_Id() {
        return Store_Id;
    }
    

    public String getStore_Name() {
        return Store_Name;
    }

    public String getStore_description() {
        return Store_description;
    }

    public BigDecimal getStore_Service_rate() {
        return Store_Service_rate;
    }

    public BigDecimal getStore_Min_order_Price() {
        return Store_Min_order_Price;
    }

    public void setStore_Name(String Store_Name) {
        this.Store_Name = Store_Name;
    }

    public void setStore_description(String Store_description) {
        this.Store_description = Store_description;
    }

    public void setStore_Service_rate(BigDecimal Store_Service_rate) {
        this.Store_Service_rate = Store_Service_rate;
    }

    public void setStore_Min_order_Price(BigDecimal Store_Min_order_Price) {
        this.Store_Min_order_Price = Store_Min_order_Price;
    }
    
    public List<Branch> getBranches() { return branches; }
    public List<Sells> getSells() { return sells; }

    public void addBranch(Branch branch) {
    branches.add(branch);
    branch.setStore(this);
}

    public void addSell(Sells sell) {
    sells.add(sell);
    sell.setStore(this);
    }   
}
