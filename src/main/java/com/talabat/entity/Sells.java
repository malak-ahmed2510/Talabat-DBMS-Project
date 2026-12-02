package com.talabat.entity;

public class Sells {
    
    private Store store ;
    private Item item ;
    private double price ;
    
    public Sells(Store store, Item item, double price) {
    this.store = store;
    this.item = item;
    this.price = price;
    }
    
    public Store getStore(){
        return store ;
    }
    
    public Item getItem(){
        return item ;
    }
    
    public double getPrice(){
        return price ;
    }
    
    public void setPrice(double price){
        if( price > 0){
           this.price = price ;
        }
        else{
           System.out.println(" Cannot Have Negative Number! ");
        }
    }
}
