package com.talabat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "CONTAINS")
public class Contains {
    @EmbeddedId
    private ContainsId id = new ContainsId();

    @ManyToOne
    @MapsId("orderId")
    @JoinColumn(name = "Order_Id", nullable = false)
    private Order order;

    @ManyToOne
    @MapsId("itemId")
    @JoinColumn(name = "Item_ID", nullable = false)
    private Item item;

    @Column(name = "Add_On", length = 100)
    private String addOn = "none";

    @Column(name = "Ordered_Quantity", nullable = false)
    private Integer orderedQuantity;

    @Column(name = "Note", length = 100)
    private String note = "none";

    public Contains() {
    }

    public Contains(Order order, Item item, String addOn, Integer orderedQuantity, String note) {
        this.order = order;
        this.item = item;
        this.addOn = addOn;
        this.orderedQuantity = orderedQuantity;
        this.note = note;
        this.id = new ContainsId(order.getOrderId(), item.getItemId());
    }

    public ContainsId getId() { 
        return id; 
    }
    
    public void setId(ContainsId id) { 
        this.id = id; 
    }

    public Order getOrder() {
        return order;
    }
    
    public void setOrder(Order order) {
        this.order = order;
    }

    public Item getItem() { 
        return item; 
    }
    
    public void setItem(Item item) { 
        this.item = item;
    }

    public String getAddOn() {
        return addOn; 
    }
    
    public void setAddOn(String addOn) {
        this.addOn = addOn;
    }

    public Integer getOrderedQuantity() {
        return orderedQuantity;
    }
    
    public void setOrderedQuantity(Integer orderedQuantity) {
        this.orderedQuantity = orderedQuantity; 
    }

    public String getNote() {
        return note; 
    }
    
    public void setNote(String note) { 
        this.note = note; 
    }
    
}
