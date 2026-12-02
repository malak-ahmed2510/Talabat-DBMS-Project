
package com.talabat.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stock")
public class Stock {

    @EmbeddedId
    private StockId id = new StockId();

    @MapsId("productId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @MapsId("branchId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @Column(nullable = false)
    private int quantityInStock;

    @Column(length = 30)
    private String status;

    public Stock() {
    }

    public Stock(Product product, Branch branch,
                 int quantityInStock, String status) {

        this.product = product;
        this.branch = branch;
        setQuantityInStock(quantityInStock);
        this.status = status;
    }

    public StockId getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public Branch getBranch() {
        return branch;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public String getStatus() {
        return status;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public void setQuantityInStock(int quantityInStock) {
        if (quantityInStock >= 0) {
            this.quantityInStock = quantityInStock;
        } else {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative"
            );
        }
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
