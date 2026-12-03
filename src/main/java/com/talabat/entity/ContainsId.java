package com.talabat.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ContainsId implements Serializable {

    @Column(name = "Order_Id")
    private long orderId;

    @Column(name = "Item_Id")
    private long itemId;

    public ContainsId() {
    }

    public ContainsId(long orderId, long itemId) {
        this.orderId = orderId;
        this.itemId = itemId;
    }

    public long getOrderId() {
        return orderId; 
    }
    
    public void setOrderId(long orderId) {
        this.orderId = orderId; 
    }

    public long getItemId() { 
        return itemId; 
    }
    
    public void setItemId(long itemId) { 
        this.itemId = itemId; 
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ContainsId that)) return false;
        return Objects.equals(orderId, that.orderId) && Objects.equals(itemId, that.itemId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, itemId);
    }
}
