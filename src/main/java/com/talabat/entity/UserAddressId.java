package com.talabat.entity;

import java.io.Serializable;
import java.util.Objects;

public class UserAddressId implements Serializable {

    private Long user;
    private String City;
    private String Street;
    private String Building_Number;
    private int Apartment_Number;

    public UserAddressId() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        
        if (!(o instanceof UserAddressId)) return false;
        
        UserAddressId other = (UserAddressId) o;
        
        return Objects.equals(user, other.user)
            && Objects.equals(City, other.City)
            && Objects.equals(Street, other.Street)
            && Objects.equals(Building_Number, other.Building_Number)
            && Apartment_Number == other.Apartment_Number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, City, Street,Building_Number, Apartment_Number);
    }
}