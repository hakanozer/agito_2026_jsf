package com.works.agito.dao;

import com.works.agito.entity.Category;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

import java.util.List;

@ApplicationScoped
public class CategoryDao {

    private EntityManager emf() {
        return JpaUtil.getEntityManager();
    }

    // Category Listesi
    public List<Category> getCategoryList() {
        EntityManager em = emf();
        try {
            return em.createQuery(
                            "SELECT c FROM Category c",
                            Category.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

}
