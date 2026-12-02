
package com.talabat.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PREPARED_ITEM")
public class PreparedItem extends Item {

    public PreparedItem() {
    }

    public PreparedItem(String name, String description) {
        super(name, description);
    }
}
