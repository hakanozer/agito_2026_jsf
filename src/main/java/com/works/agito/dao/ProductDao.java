
package com.works.agito.dao;

import com.works.agito.entity.Category;
import com.works.agito.entity.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ProductDao {

    private EntityManager emf() {
        return JpaUtil.getEntityManager();
    }

    // Transaction yönetimi
    private <T> T execute(TransactionWork<T> work) {

        EntityManager em = emf();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            T result = work.execute(em);

            tx.commit();

            return result;

        } catch (RuntimeException e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    @FunctionalInterface
    private interface TransactionWork<T> {
        T execute(EntityManager em);
    }

    // Kategori ID listesinden Category entity oluşturma
    private List<Category> getCategories(
            EntityManager em,
            List<Integer> categoryIds) {

        if (categoryIds == null || categoryIds.isEmpty()) {
            return new ArrayList<>();
        }

        List<Integer> ids = categoryIds.stream()
                .distinct()
                .toList();

        List<Category> categories = em.createQuery(
                        "SELECT c FROM Category c WHERE c.cid IN :ids",
                        Category.class)
                .setParameter("ids", ids)
                .getResultList();

        if (categories.size() != ids.size()) {
            throw new IllegalArgumentException(
                    "Geçersiz kategori seçimi.");
        }

        return new ArrayList<>(categories);
    }

    // Ürün Ekleme
    public Product save(Product product, List<Integer> categoryIds) {

        return execute(em -> {

            product.setCategories(
                    getCategories(em, categoryIds)
            );

            em.persist(product);
            em.flush();

            return product;
        });
    }

    // Ürün Listeleme
    public List<Product> findAll() {

        EntityManager em = emf();

        try {

            return em.createQuery(
                            "SELECT DISTINCT p FROM Product p " +
                                    "LEFT JOIN FETCH p.categories " +
                                    "ORDER BY p.pid DESC",
                            Product.class)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    // ID ile ürün getirme
    public Product findById(Integer id) {

        EntityManager em = emf();

        try {

            List<Product> result = em.createQuery(
                            "SELECT DISTINCT p FROM Product p " +
                                    "LEFT JOIN FETCH p.categories " +
                                    "WHERE p.pid = :id",
                            Product.class)
                    .setParameter("id", id)
                    .getResultList();

            return result.isEmpty() ? null : result.get(0);

        } finally {
            em.close();
        }
    }

    // Ürün Güncelleme
    public Product update(
            Integer id,
            Product updatedProduct,
            List<Integer> categoryIds) {

        return execute(em -> {

            Product product = em.find(Product.class, id);

            if (product == null) {
                throw new IllegalArgumentException(
                        "Güncellenecek ürün bulunamadı.");
            }

            product.setTitle(updatedProduct.getTitle());
            product.setDescription(updatedProduct.getDescription());
            product.setPrice(updatedProduct.getPrice());

            product.setCategories(
                    getCategories(em, categoryIds)
            );

            em.flush();

            return product;
        });
    }

    // Ürün Arama
    public List<Product> search(String keyword) {

        EntityManager em = emf();

        try {

            String searchValue = "%" +
                    keyword.trim().toLowerCase() + "%";

            return em.createQuery(
                            "SELECT DISTINCT p FROM Product p " +
                                    "LEFT JOIN FETCH p.categories " +
                                    "WHERE LOWER(p.title) LIKE :keyword " +
                                    "OR LOWER(p.description) LIKE :keyword " +
                                    "ORDER BY p.pid DESC",
                            Product.class)
                    .setParameter("keyword", searchValue)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    // Ürün Silme
    public boolean delete(Integer id) {

        return execute(em -> {

            Product product = em.find(Product.class, id);

            if (product == null) {
                return false;
            }

            em.remove(product);

            return true;
        });
    }

}
