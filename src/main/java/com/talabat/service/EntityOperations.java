package com.talabat.service;

import com.talabat.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.LocalDate;

public class EntityOperations {

    public static void updateUser(EntityManager em, Long id, double points) {

        em.getTransaction().begin();

        try {
            User user = em.find(User.class, id);

            if (user != null) {
                
                user.setPoints(points);
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            
            if (em.getTransaction().isActive()) {
                
                em.getTransaction().rollback();
                
            }
            throw e;
        }
    }

    public static void deleteUser(EntityManager em, Long id) {

        em.getTransaction().begin();

        try {
            User user = em.find(User.class, id);
            

            if (user != null) {
                
                if (user.getOrders().isEmpty() && user.getAddresses().isEmpty()) {
           
                    em.remove(user);
                } 
                
                else {
                    
                    System.out.println("Cannot delete related user");
                }
            }

            em.getTransaction().commit();

        } 
        
        catch (Exception e) {
            
            if (em.getTransaction().isActive()) {
                
                em.getTransaction().rollback();
                
            }
            
            throw e;
        }
    }

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("TalabatPU");
        EntityManager em = emf.createEntityManager();

        try {
            // 1. Update Operation: update points of User 1
            updateUser(em, 1L, 500.0);
            User updated = em.find(User.class, 1L);
            System.out.println("Updated User 1 points to: " + updated.getPoints());

            // 2. Delete Operation: insert a temporary user then delete it
            em.getTransaction().begin();
            User tempUser = new User("Temp", "User", "Male", 10.0, "Cash",
                    "01000000000", "temp.delete@example.com", LocalDate.of(2001, 1, 1));
            em.persist(tempUser);
            em.getTransaction().commit();
            Long tempId = tempUser.getUser_ID();
            System.out.println("Inserted temporary User with ID: " + tempId);

            deleteUser(em, tempId);
            User checkDeleted = em.find(User.class, tempId);
            System.out.println("Deleted User " + tempId + " (find result = " + checkDeleted + ")");
        } finally {
            em.close();
            emf.close();
        }
    }
}