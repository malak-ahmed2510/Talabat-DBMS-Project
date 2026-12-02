package com.talabat.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class SellsId implements Serializable {

    private Long storeId;
    private Long itemId;

    public SellsId() {
    }

    public SellsId(Long storeId, Long itemId) {
        this.storeId = storeId;
        this.itemId = itemId;
    }

    public Long getStoreId() {
        return storeId;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SellsId)) return false;

        SellsId sellsId = (SellsId) o;

        return Objects.equals(storeId, sellsId.storeId)
                && Objects.equals(itemId, sellsId.itemId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(storeId, itemId);
    }
}
