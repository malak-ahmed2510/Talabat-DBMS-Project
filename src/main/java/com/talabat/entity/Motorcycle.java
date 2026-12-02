package com.talabat.entity;
import jakarta.persistence.*;


@Entity
@Table(name = "MotorCycle")
public class Motorcycle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Motocycle_Id;
    @Column(name = "Motorcycle_license", nullable = false, length = 50)
    private String Motocycle_license;
    @Column(name = "Driving_License", nullable = false, length = 50)
    private String Driving_License;
    @Column(name = "Motorcycle_Plate", nullable = false, length = 50)
    private String Motorcycle_Plate;
    @OneToOne
    @JoinColumn(name = "Rider_Id", referencedColumnName = "Rider_Id", unique = true, nullable = false)
    private Rider rider;

    @OneToMany
    @JoinColumn(name = "Rider_Id", referencedColumnName = "Rider_Id", unique = true, nullable = false)
    private Rider rider;

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public Rider getRider() {
        return rider;
    }


    public void setMotocycle_license(String Motocycle_license) {
        this.Motocycle_license = Motocycle_license;
    }

    public void setDriving_License(String Driving_License) {
        this.Driving_License = Driving_License;
    }

    public void setMotorcycle_Plate(String Motorcycle_Plate) {
        this.Motorcycle_Plate = Motorcycle_Plate;
    }

    public Long getMotocycle_Id() {
        return Motocycle_Id;
    }

    public String getMotocycle_license() {
        return Motocycle_license;
    }

    public String getDriving_License() {
        return Driving_License;
    }

    public String getMotorcycle_Plate() {
        return Motorcycle_Plate;
    }
}
