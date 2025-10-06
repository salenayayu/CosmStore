package com.example.bean;

import com.example.dao.ProductDAO;
import com.example.dao.BrandDAO;
import com.example.dao.CategoryDAO;
import com.example.entity.Product;
import com.example.entity.Brand;
import com.example.entity.Category;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ProductBean implements Serializable {
    @EJB
    private ProductDAO productDAO;
    @EJB
    private BrandDAO brandDAO;
    @EJB
    private CategoryDAO categoryDAO;

    private List<Product> products;
    private List<Brand> brands;
    private List<Category> categories;

    private Product selectedProduct = new Product();
    private Brand selectedBrand = new Brand();
    private Category selectedCategory = new Category();

    @PostConstruct
    public void init() {
        loadAll();
    }

    public void loadAll() {
        loadProducts();
        loadBrands();
        loadCategories();
    }

    public void loadProducts() {
        products = productDAO.getAllProducts();
    }

    public void loadBrands() {
        brands = brandDAO.getAllBrands();
    }

    public void loadCategories() {
        categories = categoryDAO.getAllCategories();
    }

    public void saveProduct() {
        productDAO.save(selectedProduct);
        selectedProduct = new Product();
        loadAll(); // обновить всё
    }

    public void deleteProduct() {
        productDAO.delete(selectedProduct.getId());
        selectedProduct = new Product();
        loadAll(); // обновить всё
    }

    public void addNewProduct() {
        selectedProduct = new Product();
    }

    public void saveBrand() {
        brandDAO.save(selectedBrand);
        selectedBrand = new Brand();
        loadAll(); // обновить всё
    }

    public void deleteBrand() {
        brandDAO.delete(selectedBrand.getId());
        selectedBrand = new Brand();
        loadAll(); // обновить всё
    }

    public void addNewBrand() {
        selectedBrand = new Brand();
    }

    public void saveCategory() {
        categoryDAO.save(selectedCategory);
        selectedCategory = new Category();
        loadAll(); // обновить всё
    }

    public void deleteCategory() {
        categoryDAO.delete(selectedCategory.getId());
        selectedCategory = new Category();
        loadAll(); // обновить всё
    }

    public void addNewCategory() {
        selectedCategory = new Category();
    }

    // getters and setters
    public List<Product> getProducts() { return products; }
    public List<Brand> getBrands() { return brands; }
    public List<Category> getCategories() { return categories; }

    public Product getSelectedProduct() { return selectedProduct; }
    public void setSelectedProduct(Product selectedProduct) { this.selectedProduct = selectedProduct; }

    public Brand getSelectedBrand() { return selectedBrand; }
    public void setSelectedBrand(Brand selectedBrand) { this.selectedBrand = selectedBrand; }

    public Category getSelectedCategory() { return selectedCategory; }
    public void setSelectedCategory(Category selectedCategory) { this.selectedCategory = selectedCategory; }
}