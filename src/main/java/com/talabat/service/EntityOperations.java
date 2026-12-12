package com.talabat.service;

import com.talabat.entity.User;
import jakarta.persistence.EntityManager;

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
}