
package com.talabat.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class StockId implements Serializable {

    private Long productId;
    private Long branchId;

    public StockId() {
    }

    public StockId(Long productId, Long branchId) {
        this.productId = productId;
        this.branchId = branchId;
    }

    public Long getProductId() {
        return productId;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StockId)) return false;

        StockId stockId = (StockId) o;

        return Objects.equals(productId, stockId.productId)
                && Objects.equals(branchId, stockId.branchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, branchId);
    }
}
