
package com.works.agito.bean;

import com.works.agito.dao.CategoryDao;
import com.works.agito.entity.Category;
import com.works.agito.entity.Product;
import com.works.agito.service.ProductService;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.faces.model.SelectItem;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Named("productBean")
@ViewScoped
@Getter
@Setter
public class ProductBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ProductService productService;

    @Inject
    private CategoryDao categoryDao;

    private Product product;

    private List<Product> productList;

    private List<SelectItem> categoryOptions;

    private List<Integer> selectedCategoryIds;

    private String searchText;

    private boolean editMode;

    public ProductBean() {
        System.out.println("ProductBean Constructor Call");
    }

    // Sayfa açılışı
    @PostConstruct
    public void init() {

        System.out.println("ProductBean PostConstruct Call");

        product = new Product();

        selectedCategoryIds = new ArrayList<>();

        try {

            loadCategories();

            loadProducts();

        } catch (RuntimeException e) {

            addMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Başlangıç Hatası",
                    e.getMessage()
            );
        }
    }

    // Kategori listesini yükleme
    public void loadCategories() {

        List<Category> categories =
                categoryDao.getCategoryList();

        if (categories == null) {
            throw new IllegalStateException(
                    "Kategori listesi alınamadı.");
        }

        categoryOptions = categories.stream()
                .map(category -> new SelectItem(
                        category.getCid(),
                        category.getName()))
                .collect(Collectors.toList());
    }

    // Ürünleri listeleme
    public void loadProducts() {

        productList = productService.findAll();

        if (productList == null) {
            productList = new ArrayList<>();
        }
    }

    // Yeni ürün formu
    public void newProduct() {

        product = new Product();

        product.setPrice(BigDecimal.ZERO);

        selectedCategoryIds = new ArrayList<>();

        editMode = false;
    }

    // Ürün Ekleme
    public void save() {

        try {

            if (editMode) {
                throw new IllegalArgumentException(
                        "Güncelleme modunda yeni ürün eklenemez.");
            }

            productService.save(
                    product,
                    selectedCategoryIds
            );

            addMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Başarılı",
                    "Ürün başarıyla eklendi."
            );

            newProduct();

            loadProducts();

        } catch (RuntimeException e) {

            addMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Ürün Eklenemedi",
                    e.getMessage()
            );
        }
    }

    // Güncelleme formuna ürün getirme
    public void edit(Product selectedProduct) {

        try {

            if (selectedProduct == null ||
                    selectedProduct.getPid() == null) {

                throw new IllegalArgumentException(
                        "Geçersiz ürün seçimi.");
            }

            product = productService.findById(
                    selectedProduct.getPid()
            );

            selectedCategoryIds = product.getCategories()
                    .stream()
                    .map(Category::getCid)
                    .collect(Collectors.toCollection(
                            ArrayList::new));

            editMode = true;

        } catch (RuntimeException e) {

            addMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Düzenleme Hatası",
                    e.getMessage()
            );
        }
    }

    // Ürün Güncelleme
    public void update() {

        try {

            if (!editMode ||
                    product == null ||
                    product.getPid() == null) {

                throw new IllegalArgumentException(
                        "Güncellenecek ürün seçilmedi.");
            }

            productService.update(
                    product.getPid(),
                    product,
                    selectedCategoryIds
            );

            addMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Başarılı",
                    "Ürün başarıyla güncellendi."
            );

            newProduct();

            loadProducts();

        } catch (RuntimeException e) {

            addMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Güncelleme Hatası",
                    e.getMessage()
            );
        }
    }

    // Ürün Arama
    public void search() {

        try {

            if (searchText != null &&
                    searchText.trim().length() > 150) {

                throw new IllegalArgumentException(
                        "Arama metni en fazla 150 karakter olabilir.");
            }

            productList = productService.search(searchText);

            addMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Arama",
                    productList.isEmpty()
                            ? "Arama kriterine uygun ürün bulunamadı."
                            : productList.size() + " ürün bulundu."
            );

        } catch (RuntimeException e) {

            addMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Arama Hatası",
                    e.getMessage()
            );
        }
    }

    // Aramayı temizleme
    public void clearSearch() {

        searchText = null;

        loadProducts();

    }

    // Ürün Silme
    public void delete(Integer id) {

        try {

            if (id == null || id <= 0) {
                throw new IllegalArgumentException(
                        "Geçersiz ürün ID.");
            }

            productService.delete(id);

            addMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Başarılı",
                    "Ürün başarıyla silindi."
            );

            loadProducts();

            if (product != null &&
                    id.equals(product.getPid())) {

                newProduct();
            }

        } catch (RuntimeException e) {

            addMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Silme Hatası",
                    e.getMessage()
            );
        }
    }

    // Kategori isimlerini tablo için birleştirme
    public String getCategoryNames(Product item) {

        if (item == null ||
                item.getCategories() == null ||
                item.getCategories().isEmpty()) {

            return "-";
        }

        return item.getCategories()
                .stream()
                .map(Category::getName)
                .collect(Collectors.joining(", "));
    }

    // Form mesajları
    private void addMessage(
            FacesMessage.Severity severity,
            String summary,
            String detail) {

        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(severity, summary, detail)
        );
    }

}
