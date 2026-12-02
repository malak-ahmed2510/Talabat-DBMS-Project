package com.talabat.entity;
import java.util.ArrayList;
import java.util.List;

public class Item {
    
    private int item_Id ;
    private String name ;
    private String description ;
    
    private List<Sells> sells = new ArrayList<>();
    
    public Item(int item_Id,String name,String description){
    this.item_Id = item_Id ;
    this.name = name ;
    this.description = description ;
    }
    
    public int getItemId(){
        return item_Id ;
    }
    
    public String getItemName(){
        return name ;
    }
    
    public String getItemDescription(){
        return description ;
    }
    
    public void setItemname(String name){
        this.name = name ;
    }
    
    public void setItemDescription(String description){
        this.description = description ;
    }
    
    public void addSell(Sells sell) {
        sells.add(sell);
    }
    
    public List<Store> getStoresForThisItem(){
       List<Store> stores = new ArrayList<>();
       for (Sells sell : sells) {
            stores.add(sell.getStore());
       }
       return stores ;
    }
}



