package com.works.agito.service;

import com.works.agito.dao.ProductDao;
import com.works.agito.entity.Product;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class ProductService {

    @Inject
    private ProductDao productDao;

    // Ortak validasyon
    private void validateProduct(
            Product product,
            List<Integer> categoryIds) {

        if (product == null) {
            throw new IllegalArgumentException(
                    "Ürün bilgileri boş olamaz.");
        }

        String title = product.getTitle();

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "Ürün adı zorunludur.");
        }

        if (title.trim().length() > 150) {
            throw new IllegalArgumentException(
                    "Ürün adı en fazla 150 karakter olabilir.");
        }

        String description = product.getDescription();

        if (description != null &&
                description.length() > 1000) {

            throw new IllegalArgumentException(
                    "Açıklama en fazla 1000 karakter olabilir.");
        }

        BigDecimal price = product.getPrice();

        if (price == null ||
                price.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Ürün fiyatı sıfırdan büyük olmalıdır.");
        }

        if (categoryIds == null ||
                categoryIds.isEmpty()) {

            throw new IllegalArgumentException(
                    "En az bir kategori seçmelisiniz.");
        }

        if (categoryIds.stream().anyMatch(
                id -> id == null || id <= 0)) {

            throw new IllegalArgumentException(
                    "Geçersiz kategori ID değeri.");
        }
    }

    // Ürün Ekleme
    public Product save(
            Product product,
            List<Integer> categoryIds) {

        validateProduct(product, categoryIds);

        product.setTitle(product.getTitle().trim());

        if (product.getDescription() != null) {
            product.setDescription(
                    product.getDescription().trim());
        }

        return productDao.save(product, categoryIds);
    }

    // Ürün Listeleme
    public List<Product> findAll() {

        return productDao.findAll();
    }

    // ID ile ürün getirme
    public Product findById(Integer id) {

        validateId(id);

        Product product = productDao.findById(id);

        if (product == null) {
            throw new IllegalArgumentException(
                    "Ürün bulunamadı.");
        }

        return product;
    }

    // Ürün Güncelleme
    public Product update(
            Integer id,
            Product product,
            List<Integer> categoryIds) {

        validateId(id);

        validateProduct(product, categoryIds);

        product.setTitle(product.getTitle().trim());

        if (product.getDescription() != null) {
            product.setDescription(
                    product.getDescription().trim());
        }

        return productDao.update(id, product, categoryIds);
    }

    // Ürün Arama
    public List<Product> search(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }

        if (keyword.trim().length() > 150) {
            throw new IllegalArgumentException(
                    "Arama metni çok uzun.");
        }

        return productDao.search(keyword);
    }

    // Ürün Silme
    public void delete(Integer id) {

        validateId(id);

        boolean deleted = productDao.delete(id);

        if (!deleted) {
            throw new IllegalArgumentException(
                    "Silinecek ürün bulunamadı.");
        }
    }

    private void validateId(Integer id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Geçersiz ürün ID.");
        }
    }

}
