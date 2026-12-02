package com.talabat.entity;

import java.io.Serializable;
import java.util.Objects;

public class RiderAddressId implements Serializable {

    private Long rider;
    private String City;
    private String Street;
    private int Building_Number;

    public RiderAddressId() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (!(o instanceof RiderAddressId)) return false;

        RiderAddressId other = (RiderAddressId) o;

        return Objects.equals(rider, other.rider)
            && Objects.equals(City, other.City)
            && Objects.equals(Street, other.Street)
            && Building_Number == other.Building_Number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rider, City, Street,
                            Building_Number);
    }
}
