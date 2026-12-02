package com.talabat.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "sells")
public class Sells {

    @EmbeddedId
    private SellsId id = new SellsId();

    @MapsId("storeId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id")
    private Store store;

    @MapsId("itemId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id")
    private Item item;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    public Sells() {
    }

    public Sells(Store store, Item item, BigDecimal price) {
        this.store = store;
        this.item = item;
        setPrice(price);
    }

    public SellsId getId() {
        return id;
    }

    public Store getStore() {
        return store;
    }

    public Item getItem() {
        return item;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public void setPrice(BigDecimal price) {
        if (price != null && price.compareTo(BigDecimal.ZERO) > 0) {
            this.price = price;
        } else {
            throw new IllegalArgumentException("Price must be positive");
        }
    }
}