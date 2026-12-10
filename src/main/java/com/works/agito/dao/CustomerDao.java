
package com.works.agito.dao;

import com.works.agito.entity.Customer;
import com.works.agito.utils.PasswordUtil;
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
        String encryptedPassword = PasswordUtil.encrypt(customer.getPassword());
        customer.setPassword(encryptedPassword);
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

    // Emalil ve passsword ile giriş
    public Customer login(String email, String password) {
        EntityManager em = emf();
        Customer customer = null;
        try {
            customer = emailCheck(email);
            if (customer != null) {
                boolean passwordCheck = PasswordUtil.verify(password, customer.getPassword());
                if (passwordCheck) {
                    return customer;
                }
            }
        }catch (Exception e) {

        }finally {
            em.close();
        }
        return null;
    }




}
