package com.works.agito.dao;

import com.works.agito.entity.Customer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CustomerDao {

    // veritbanı işlemleri için gerekli metodlar buraya eklenecek.
    private EntityManager emf() {
        return JpaUtil.getEntityManager();
    }

    // email ile customer kontrolü yapma
    public Customer emailCheck(String email) {
        try {
            return emf().createQuery(
                    "SELECT c FROM Customer c WHERE c.email = :email", Customer.class)
                    .setParameter("email", email)
                    .getSingleResult();
         } catch (Exception e) {
             return null;
         }
    }



}
