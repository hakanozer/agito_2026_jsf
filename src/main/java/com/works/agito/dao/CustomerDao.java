
package com.works.agito.dao;

import com.works.agito.entity.Customer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@ApplicationScoped
public class CustomerDao {

    private EntityManager emf() {
        return JpaUtil.getEntityManager();
    }

    // Email ile Customer kontrolü
    public Customer emailCheck(String email) {
        EntityManager em = emf();
        try {
            return em.createQuery(
                            "SELECT c FROM Customer c WHERE c.email = :email",
                            Customer.class)
                    .setParameter("email", email)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } finally {
            em.close();
        }
    }

    // Customer kaydetme
    public Customer saveCustomer(Customer customer) {
        EntityManager em = emf();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(customer);
            tx.commit();
            return customer;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException(
                    "Customer kayıt işlemi başarısız!", e
            );
        } finally {
            em.close();
        }
    }

}
