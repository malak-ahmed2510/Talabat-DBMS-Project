package com.talabat.main;

import com.talabat.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Talabat {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("TalabatPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            
            User u1 = new User("Ahmed", "Hassan", "Male", 150.0, "Credit Card", "01012345678", "ahmed@example.com", LocalDate.of(2000, 5, 14));
            User u2 = new User("Sara", "Mohamed", "Female", 230.0, "Cash", "01198765432", "sara@example.com", LocalDate.of(2002, 8, 22));
            em.persist(u1);
            em.persist(u2);
            em.flush();

            
            UserAddress ua1 = new UserAddress();
            ua1.setUser(u1); ua1.setCity("Cairo"); ua1.setStreet("Abbas El Akkad"); ua1.setBuilding_Number("15"); ua1.setApartment_Number(4);
            UserAddress ua2 = new UserAddress();
            ua2.setUser(u2); ua2.setCity("Giza"); ua2.setStreet("Dokki St"); ua2.setBuilding_Number("22"); ua2.setApartment_Number(7);
            em.persist(ua1);
            em.persist(ua2);

            
            Rider r1 = new Rider("Karim", "Adel", "Mahmoud", "Male", "30001010101234", "01211112222", LocalDate.of(1998, 3, 10));
            Rider r2 = new Rider("Omar", "Tarek", "Ali", "Male", "29905050105678", "01533334444", LocalDate.of(1999, 11, 25));
            em.persist(r1);
            em.persist(r2);
            em.flush();

            
            RiderAddress ra1 = new RiderAddress();
            ra1.setRider(r1); ra1.setCity("Cairo"); ra1.setStreet("Shubra St"); ra1.setBuilding_Number(10);
            RiderAddress ra2 = new RiderAddress();
            ra2.setRider(r2); ra2.setCity("Cairo"); ra2.setStreet("Maadi St 9"); ra2.setBuilding_Number(33);
            em.persist(ra1);
            em.persist(ra2);

            
            em.persist(new Bike(r1));
            em.persist(new Bike(r2));
            em.persist(new Motorcycle(r1, "MC-1001", "DL-9001", "ABC-123"));
            em.persist(new Motorcycle(r2, "MC-1002", "DL-9002", "XYZ-789"));

            
            Store s1 = new Store("Bazooka", new BigDecimal("100.00"), "Fried chicken", new BigDecimal("5.00"));
            Store s2 = new Store("Carrefour", new BigDecimal("50.00"), "Supermarket", new BigDecimal("3.50"));
            em.persist(s1);
            em.persist(s2);
            em.flush();

            
            Branch b1 = new Branch(s1, "02240111111", LocalTime.of(10, 0), LocalTime.of(2, 0), new BigDecimal("25.00"), 35, "Cairo", "Makram Ebeid", "45");
            Branch b2 = new Branch(s2, "02240222222", LocalTime.of(8, 0), LocalTime.of(23, 59), new BigDecimal("20.00"), 30, "Giza", "Lebanon Sq", "12");
            em.persist(b1);
            em.persist(b2);
            em.flush();

            
            PreparedItem pItem1 = new PreparedItem("Chicken Meal", "Crispy chicken with fries");
            PreparedItem pItem2 = new PreparedItem("Cheese Burger", "Beef burger with cheese");
            Product prod1 = new Product("Water 1L", "Mineral water");
            Product prod2 = new Product("Chocolate Bar", "Dark chocolate 100g");
            em.persist(pItem1);
            em.persist(pItem2);
            em.persist(prod1);
            em.persist(prod2);
            em.flush();

            
            em.persist(new Sells(s1, pItem1, new BigDecimal("180.00")));
            em.persist(new Sells(s1, pItem2, new BigDecimal("140.00")));
            em.persist(new Sells(s2, prod1, new BigDecimal("25.00")));
            em.persist(new Sells(s2, prod2, new BigDecimal("65.00")));
            em.persist(new Stock(prod1, b2, 120, "In Stock"));
            em.persist(new Stock(prod2, b2, 45, "In Stock"));

            
            Order o1 = new Order(u1, b1, r1, "Delivered", "Credit Card", "Ring the bell");
            Order o2 = new Order(u2, b2, r2, "Preparing", "Cash on Delivery", "No instructions");
            em.persist(o1);
            em.persist(o2);
            em.flush();

            
            em.persist(new Contains(o1, pItem1, "Garlic Sauce", 1, "Extra crispy"));
            em.persist(new Contains(o2, prod1, "none", 2, "Chilled"));

            em.getTransaction().commit();
            System.out.println("Done!");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
