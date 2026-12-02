package com.talabat.entity;
import java.util.ArrayList;
import java.util.List;

public class Product extends Item {

    private List<Stock> stocks = new ArrayList<>();

    public Product(int item_Id, String name, String description) {
        super(item_Id,name,description);
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }
}
