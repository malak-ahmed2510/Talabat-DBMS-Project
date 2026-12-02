
package com.talabat.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("PRODUCT")
public class Product extends Item {

    @OneToMany(mappedBy = "product")
    private List<Stock> stocks = new ArrayList<>();

    public Product() {
    }

    public Product(String name, String description) {
        super(name, description);
    }

    public List<Stock> getStocks() {
        return stocks;
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
        stock.setProduct(this);
    }
}
